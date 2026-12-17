#!/usr/bin/env python3
"""
双仓（代码仓 + Obsidian 笔记仓）Git 提交前置预检脚本 (Zero-Dependency)
职责：
  1. 自动识别双端路径（Windows / macOS），盘点双仓实质变更、纯 CRLF/空白假改动与 `.obsidian` 视图噪音；
  2. 拦截可疑草稿/临时文件/大二进制（>2MB），提示停下询问用户；
  3. 扫描所有新增行（+）与未跟踪文本文件中的敏感信息：
     - 常见密钥前缀：sk- / ghp_ / github_pat_ / AKIA / LTAI（阿里云）/ AIza（Gemini）/ PRIVATE KEY
     - 硬编码密码/密钥赋值：password / passwd / secret / api_key / access_key / token 等
     - 非内网 / 非标准示例的真实公网 IPv4 地址（防云服务器公网 IP 泄露）
  4. 校验远端拓扑（确认笔记仓未绑公开远端，提醒代码仓双远端绿墙状态）。

退出码：
  0 = 无高危告警（可按拆单规范正常暂存提交）
  2 = 命中 [SECRET_ALERT] 或 [ASK_USER_FILE]，AI 必须暂停并向用户确认！
"""

import argparse
import ipaddress
import os
import re
import subprocess
import sys

# 高置信度密钥特征
SECRET_PATTERNS = [
    ('API_KEY_SK', re.compile(r'\bsk-[A-Za-z0-9_-]{16,}\b')),
    ('GITHUB_TOKEN', re.compile(r'\b(?:ghp_[A-Za-z0-9]{20,}|github_pat_[A-Za-z0-9_]{20,})\b')),
    ('AWS_OR_ALIYUN_AK', re.compile(r'\b(?:AKIA[0-9A-Z]{16}|LTAI[A-Za-z0-9]{12,24})\b')),
    ('GOOGLE_API_KEY', re.compile(r'\bAIza[0-9A-Za-z_-]{35}\b')),
    ('SLACK_OR_GITLAB_TOKEN', re.compile(r'\b(?:xox[baprs]-[A-Za-z0-9-]{15,}|glpat-[A-Za-z0-9_-]{16,})\b')),
    ('PRIVATE_KEY_HEADER', re.compile(r'-----BEGIN [A-Z0-9 ]*PRIVATE KEY-----')),
]

# 硬编码敏感字段赋值（跳过常见占位符与代码变量引用）
CRED_ASSIGN_RE = re.compile(
    r'(?i)\b(password|passwd|pwd|secret|api[_-]?key|access[_-]?key[_-]?secret|jwt[_-]?secret|private[_-]?key|auth[_-]?token)\b'
    r'\s*[:=]\s*[\'"]?([^\s\'"#;,`<>(){}\[\]]{4,})[\'"]?'
)
SAFE_CRED_VALUES = {
    'null', 'none', 'true', 'false', 'empty', 'changeme', 'password', 'secret',
    'your_password', 'your_api_key', 'your_secret', 'your_token', 'example',
    'xxxxxx', '******', '123456', 'root', 'admin', 'guest', 'test', 'string',
}

IPV4_RE = re.compile(r'(?<![0-9A-Za-z._/-])(\d{1,3}(?:\.\d{1,3}){3})(?![0-9A-Za-z._-])')
SAFE_PUBLIC_DNS = {
    '8.8.8.8', '8.8.4.4', '1.1.1.1', '1.0.0.1',
    '114.114.114.114', '223.5.5.5', '223.6.6.6', '119.29.29.29', '9.9.9.9',
}

SUSPICIOUS_PATH_RE = re.compile(r'(?i)(?:^|/)(?:temp|tmp|scratch)/|未命名|\.bak$|\.orig$|\.tmp$')
OBSIDIAN_NOISE_FILES = {'.obsidian/graph.json', '.obsidian/workspace.json', '.obsidian/workspace-mobile.json'}
BINARY_EXTS = {'.png', '.jpg', '.jpeg', '.gif', '.webp', '.pdf', '.pptx', '.jar', '.war', '.zip', '.gz', '.bin', '.class', '.exe'}


def mask_secret(val: str) -> str:
    if len(val) <= 6:
        return '***'
    return val[:3] + '***' + val[-2:]


def is_safe_ip(ip_str: str) -> bool:
    if ip_str in SAFE_PUBLIC_DNS:
        return True
    parts = ip_str.split('.')
    if any(int(p) > 255 for p in parts):
        return True  # 非法 IP（多为章节编号如 3.14.1.2）
    if parts[0] == '255' or parts[-1] == '255' or ip_str.startswith('255.'):
        return True  # 子网掩码（如 255.255.240.0）
    try:
        ip = ipaddress.ip_address(ip_str)
        return (
            ip.is_private
            or ip.is_loopback
            or ip.is_link_local
            or ip.is_multicast
            or ip.is_reserved
            or ip.is_unspecified
        )
    except ValueError:
        return True


def run_git(repo: str, args: list) -> subprocess.CompletedProcess:
    cmd = ['git', '-c', 'core.quotepath=false', '-C', repo] + args
    return subprocess.run(cmd, capture_output=True, text=True, encoding='utf-8', errors='replace')


def scan_line_for_secrets(line: str, rel_path: str, lineno_hint: str, alerts: list):
    # 跳过纯模板示例文件与本脚本自身（本脚本内含密钥检测说明与特征定义）
    norm_path = rel_path.replace('\\', '/')
    if norm_path.endswith(('.example', 'git_preflight.py')):
        return

    for label, pat in SECRET_PATTERNS:
        m = pat.search(line)
        if m:
            alerts.append(f'{rel_path}:{lineno_hint} [{label}] {mask_secret(m.group(0))}')

    cm = CRED_ASSIGN_RE.search(line)
    if cm:
        key_name, val = cm.group(1), cm.group(2)
        low_val = val.lower().strip('._-*')
        if (
            low_val
            and val.lower() not in SAFE_CRED_VALUES
            and not val.startswith(('$', '{', '<', 'http://', 'https://', 'env.', 'System.', 'os.'))
            and 'example' not in val.lower()
            and 'your' not in val.lower()
            and 'placeholder' not in val.lower()
            and '***' not in val
        ):
            # 在 Markdown 笔记正文中仅拦截高风险配置行；在代码/配置文件中严格拦截
            is_config_or_code = not rel_path.endswith('.md')
            if is_config_or_code or len(val) >= 8:
                alerts.append(f'{rel_path}:{lineno_hint} [CREDENTIAL_ASSIGN:{key_name}] {mask_secret(val)}')

    # 公网 IP 检查（计网 08-ComputerNetworks 教材手算章节除外，但配置/脚本/环境笔记一律严查）
    skip_ip_for_cn_textbook = ('08-ComputerNetworks' in rel_path.replace('\\', '/'))
    if not skip_ip_for_cn_textbook:
        for im in IPV4_RE.finditer(line):
            ip_s = im.group(1)
            if not is_safe_ip(ip_s):
                alerts.append(f'{rel_path}:{lineno_hint} [PUBLIC_IPV4] {ip_s}')


def inspect_repo(label: str, repo: str) -> int:
    print(f'================ {label}: {repo} ================')
    if not os.path.isdir(os.path.join(repo, '.git')):
        print(f'  [SKIP] Not a git repository: {repo}\n')
        return 0

    # 1. 远端检查
    rem = run_git(repo, ['remote', '-v'])
    if rem.returncode != 0:
        print(f'  [GIT_EXEC_ERR] {rem.stderr.strip()}')
        return 1
    rem_lines = [l.strip() for l in rem.stdout.splitlines() if '(push)' in l]
    for rl in rem_lines:
        print(f'  [REMOTE] {rl}')
    if label == 'CODE_REPO' and not any('github.com' in l.lower() for l in rem_lines):
        print('  [REMOTE_TIP] 当前代码仓仅配置了 Gitee push 地址，未检测到 GitHub push 地址（注意核对 60 天 GitHub 绿墙同步）')
    if label == 'VAULT_REPO' and any('github.com' in l.lower() for l in rem_lines):
        print('  [REMOTE_WARN] 笔记仓包含个人日记与目标，请确认远端 GitHub 仓库为 Private 私有状态！')

    # 2. 状态盘点
    st = run_git(repo, ['status', '--porcelain', '-uall'])
    entries = st.stdout.splitlines()
    if not entries:
        print('  [CLEAN] 工作区干净，无待提交变更。\n')
        return 0

    real_changes = []
    noise_candidates = []
    ask_user_files = []
    secret_alerts = []

    for entry in entries:
        if len(entry) < 4:
            continue
        xy = entry[:2]
        rel = entry[3:].strip()
        if ' -> ' in rel:
            rel = rel.split(' -> ', 1)[1].strip()
        rel_norm = rel.replace('\\', '/')
        full_path = os.path.join(repo, *rel_norm.split('/'))

        # 检查大文件或空草稿/可疑临时文件
        if os.path.isfile(full_path):
            sz = os.path.getsize(full_path)
            if sz > 2 * 1024 * 1024:
                ask_user_files.append(f'{rel_norm} (LARGE_FILE: {sz / 1024 / 1024:.2f} MB)')
            elif sz == 0 and rel_norm.endswith(('.md', '.base', '.sh', '.java')):
                ask_user_files.append(f'{rel_norm} (EMPTY_0_BYTE_FILE)')

        if SUSPICIOUS_PATH_RE.search(rel_norm) and 'D' not in xy:
            ask_user_files.append(f'{rel_norm} (SUSPICIOUS_TEMP_OR_DRAFT)')

        # 区分未跟踪 vs 已跟踪修改
        if xy == '??':
            real_changes.append((xy, rel_norm))
            ext = os.path.splitext(rel_norm)[1].lower()
            if os.path.isfile(full_path) and ext not in BINARY_EXTS and os.path.getsize(full_path) <= 1024 * 1024:
                with open(full_path, encoding='utf-8', errors='ignore') as f:
                    for idx, line in enumerate(f, 1):
                        scan_line_for_secrets(line, rel_norm, f'L{idx}', secret_alerts)
        elif 'D' in xy:
            real_changes.append((xy, rel_norm))
        else:
            # 检查是否为纯 CRLF / 纯空白 / Obsidian UI 抖动噪音
            diff_crlf = run_git(repo, ['diff', 'HEAD', '--ignore-cr-at-eol', '--', rel_norm]).stdout
            diff_ws = run_git(repo, ['diff', 'HEAD', '--ignore-cr-at-eol', '-w', '--', rel_norm]).stdout
            if not diff_crlf.strip():
                noise_candidates.append(f'{rel_norm} (CRLF_ONLY_0_DIFF -> 建议 git restore)')
                continue
            if rel_norm in OBSIDIAN_NOISE_FILES:
                noise_candidates.append(f'{rel_norm} (OBSIDIAN_UI_STATE -> 无实质配置变更建议 git restore)')
                continue
            if not diff_ws.strip():
                noise_candidates.append(f'{rel_norm} (WHITESPACE_ONLY_TOUCH -> 核对无误可 git restore)')
                continue

            real_changes.append((xy, rel_norm))
            # 仅扫描本次新增行（+）
            for dl in diff_crlf.splitlines():
                if dl.startswith('+') and not dl.startswith('+++'):
                    scan_line_for_secrets(dl[1:], rel_norm, 'DIFF+', secret_alerts)

    print(f'\n  [1] 实质变更文件 ({len(real_changes)}):')
    for xy, p in real_changes[:60]:
        print(f'      {xy} {p}')
    if len(real_changes) > 60:
        print(f'      ... 及另外 {len(real_changes) - 60} 个文件')

    if noise_candidates:
        print(f'\n  [2] 疑似误触/纯空白/UI噪音 ({len(noise_candidates)}):')
        for n in noise_candidates:
            print(f'      [NOISE] {n}')

    blocking = 0
    if ask_user_files:
        blocking = 2
        print(f'\n  [3] ⚠️ 需先向用户确认的可疑/草稿/大文件 ({len(ask_user_files)}):')
        for a in ask_user_files:
            print(f'      [ASK_USER_FILE] {a}')

    if secret_alerts:
        blocking = 2
        print(f'\n  [4] 🛑 命中敏感密钥/账密/公网 IP 拦截 ({len(secret_alerts)}) —— 严禁直接提交，必须停下询问用户！')
        for s in secret_alerts[:30]:
            print(f'      [SECRET_ALERT] {s}')

    print()
    return blocking


def detect_defaults() -> tuple:
    if os.name == 'nt':
        code_def = r'f:\001_Project\remote\300-learn-part-project-version3\300-learn-part-project'
        vault_def = r'A:\01-home\200-MarkdownHome\01-\obsidian_version2'
    else:
        code_def = '/Users/m/Home/300-ProjectHome/300-LearnPartProject'
        vault_def = '/Users/m/Home/200-MarkdownHome/version_2'
    return code_def, vault_def


def main():
    code_def, vault_def = detect_defaults()
    parser = argparse.ArgumentParser(description='双仓 Git 提交前置预检（噪音过滤 + 密钥/公网IP硬拦截）')
    parser.add_argument('--code-repo', default=code_def, help='代码仓根路径')
    parser.add_argument('--vault-repo', default=vault_def, help='Obsidian 笔记仓根路径')
    args = parser.parse_args()

    rc1 = inspect_repo('CODE_REPO', os.path.abspath(args.code_repo))
    rc2 = inspect_repo('VAULT_REPO', os.path.abspath(args.vault_repo))
    sys.exit(2 if (rc1 == 2 or rc2 == 2) else (1 if (rc1 == 1 or rc2 == 1) else 0))


if __name__ == '__main__':
    main()
