# 305-Linux/02-Linux · Linux 工程实战脚本仓与跨会话进度中枢

> **给 AI（伴学 Gemini / 架构 Antigravity）的冷启动必读**：
> 本文件是跨对话框的**唯一学习进度与错题记忆源（SSOT）**。开启任何新对话后，先读本文件确认「当前所处轨道、上次断点、已写脚本与历史薄弱点」，再按需读取对应 `.sh` 脚本与 Obsidian 单章笔记（**严禁全库乱扫**）。

---

## 1. 双目录绑定与三机运行环境

- **本代码与脚本实验仓（读写 `.sh` / `.service` / `.conf`）**：
  - macOS：`/Users/m/Home/300-ProjectHome/300-LearnPartProject/305-Linux/02-Linux`
  - Windows：`A:\01-home\300-ProjectHome\300-LearnPartProject\305-Linux\02-Linux`（或按实际工作区盘符，WSL2 内建议软链或拷入 `~/linux-lab/` 运行，严禁在 `/mnt/` 跨界盘测 I/O 与权限）
- **配套 Obsidian 知识库（笔记与练习靶场）**：
  - macOS：`/Users/m/Home/200-MarkdownHome/version_2/01-learn/05-Tools/02-Linux`
  - Windows：`A:\01-home\200-MarkdownHome\01-\obsidian_version2\01-learn\05-Tools\02-Linux`
  - **必读路线与盲区熔断规则**：优先读库内 `95-学习指南-Linux非线性实战路线与盲区破局手册.md` 与 `97-练习路线-WSL2与Ubuntu云服务器三级实操与故障注入靶场.md`
- **三机实验分工**：
  - **Windows 主力**：在 **WSL2 Ubuntu 26.04** 终端运行本目录脚本与命令（冻结 WSL Arch）；
  - **Mac 终端**：写脚本与看笔记；**严禁在 macOS 原生 Darwin/BSD 终端硬跑 Linux 系统/内核实验**，做实验一律 `ssh` 连云服务器；
  - **Ubuntu 26.04 公网云服务器**（2027-05 到期）：真实公网靶场（SSH 加固、UFW、TLS、OOM 尸检）+ 全栈 AI Agent 王牌项目生产机。
- **脚本安全与换行符红线**：
  - 本目录已配 `.gitattributes` 强制 `*.sh` / `*.service` 使用 `LF` 换行符；
  - **严禁在任何 `.sh`、配置文件或本文档中写入真实公网 IP、SSH 私钥、数据库密码或大模型 API Key**（本地测试敏感变量一律放 `.env`，已被 `.gitignore` 忽略）。

---

## 2. 实验脚本目录组织约定

在本目录下按 `97-练习路线` 的 Lab 编号创建子目录存放你亲手写的脚本与配置样板：

```text
305-Linux/02-Linux/
├── CLAUDE.md                 # 本文件：跨会话进度中枢、错题台账与双 AI 交接协议
├── .gitattributes            # 强制 LF 换行符防 Windows CRLF 炸裂
├── .gitignore                # 屏蔽 .env / 密钥 / 日志 / dump 快照
├── lab01-server-init/        # 云主机基线初始化脚本、sshd hardening 与 ufw 预演
├── lab02-ssh-tunnel/         # SSH config 脱敏模板与 3307 隧道连通性自检脚本
├── lab03-atomic-deploy/      # deploy-agent.sh (set -Eeuo pipefail + flock + ln -sfn + Actuator 回滚) & agent-app.service
├── lab04-log-mining/         # 模拟日志生成器与 grep/sed/awk/jq 流式缉凶单行脚本
├── lab05-ghost-fd/           # deleted 幽灵文件复现与 /proc/<PID>/fd 截断救援脚本
├── lab06-cpu-proc/           # Java 高耗 CPU 线程 tid->0xnid->jstack 自动化定位小脚本
├── lab07-oom-cgroup/         # Cgroups v2 内存围栏与 MaxRAMPercentage 对比复现脚本
├── lab08-strace-curl/        # curl 四段耗时探测包装脚本与 strace 采样练习
└── lab09-10-container-net/   # unshare/nsenter 救火、手搓 veth+bridge 组网实验脚本
```

---

## 3. 跨会话实时进度总表（每次交接必更新）

- **当前激活轨道**：`轨道 A · 云服务器与双端开荒轨`（详见笔记 `95-学习指南`）
- **当前下次断点**：从 `01` 章 & `03` 章的「3 分钟免修测试」起手，准备完成 `Lab 01` 云服务器安全初始化
- **时间盒预算护栏**：轨道 A + 轨道 B 合计封顶 `12 ~ 15 小时`，跑通云端托管后立刻切回 Spring Boot / Vue 3 / AI Agent 项目主线！

### A. 章节掌握度追踪（对齐 Obsidian Frontmatter `status`）

| 轨道 | 章号 | 章节简称 | 当前状态 | 免修/实操备注 | 最近更新 |
| :---: | :---: | :--- | :---: | :--- | :---: |
| A | `01` | Linux 哲学、VFS 目录与 WSL2/云主机基线 | ⏳ 未开始 | 重点测 WSL2 `/mnt/c` 边界与 `timedatectl` | 2026-12-10 |
| B | `02` | 文件操作、inode 硬软链接与检索归档 | ⏳ 未开始 | 重点练 `ln -sfn`、`find -print`、`rsync -avzP` | 2026-12-10 |
| A | `03` | 用户权限、Capabilities 与 SSH 安全隧道 | ⏳ 未开始 | 重点练 `ed25519`、`ssh.socket`、UFW、`3307` 隧道 | 2026-12-10 |
| B | `11` | 标准流、管道重定向与线上日志捞取 | ⏳ 未开始 | 重点练 `2>&1` 顺序、`truncate -s 0`、MDC 捞取 | 2026-12-10 |
| B | `12` | 防御式 Shell 规范与 Java 自动化发版脚本 | ⏳ 未开始 | 重点手写 `deploy-agent.sh` 自动探活回滚 | 2026-12-10 |
| B | `21` | 进程模型、信号机制与 Java 优雅停机 | ⏳ 未开始 | 重点区分 `D/Z` 态、`SIGTERM(15)` 与容器 `PID 1` | 2026-12-10 |
| B | `22` | systemd 服务托管、journalctl 与定时任务 | ⏳ 未开始 | 重点手写 `agent-app.service`（含 `143` 与 `LimitNOFILE`） | 2026-12-10 |
| B | `23` | APT 包管理（DEB822）、多版本与 TLS 信任链 | ⏳ 未开始 | 重点看 `ubuntu.sources` 与双轨 CA 证书排障 | 2026-12-10 |
| B | `31` | 网络诊断 `ip/ss`、连接队列与防火墙实战 | ⏳ 未开始 | 重点看 `Recv-Q/Send-Q` 双语义、`netplan try`、Docker 绕 UFW | 2026-12-10 |
| C | `32` | 存储 I/O 栈、Page Cache 空间悬案与句柄泄漏 | ⏳ 未开始 | 配合 OS 文件系统章；练 `lsof +L1` 与 `fstab` 验证 | 2026-12-10 |
| C | `33` | 系统监控 USE 方法与 Java 线上联合排障 | ⏳ 未开始 | 配合 OS 进程/内存章；练 CPU 4 步法与 `dmesg` OOM | 2026-12-10 |
| C | `41` | 内核窗口 `procfs/sysfs/sysctl` 与 `strace` | ⏳ 未开始 | 二波深潜：活体 Java `/proc/<PID>/` 七刀解剖 | 2026-12-10 |
| C | `42` | 容器基石 Namespace、`nsenter`、Cgroups v2、OverlayFS | ⏳ 未开始 | 学 Docker 前一天点亮；必练宿主机 `nsenter` 救火 | 2026-12-10 |
| C | `43` | 虚拟网络 `veth`、Bridge、`iptables` 与 `conntrack` | ⏳ 未开始 | 学 Docker 前一天点亮；手搓 10 行虚拟网桥 | 2026-12-10 |
| 选修 | `81` | 现代终端效率 CLI 工具箱与原生平替对照 | ⏳ 未开始 | 闲暇按需翻查，熟记原生平替命令 | 2026-12-10 |

### B. 10 大 Mini-Lab 实操与 `.sh` 脚本验收台账

| Lab | 实验主题 | 本地脚本目录 | 验收状态 | 实机运行环境与遗留问题 |
| :---: | :--- | :--- | :---: | :--- |
| Lab 01 | WSL2 性能实测 + 云主机时区/非 root/SSH/UFW 加固 | `lab01-server-init/` | ⬜ 待做 | — |
| Lab 02 | SSH 本地端口转发隧道 `127.0.0.1:3307` 直连内网 MySQL | `lab02-ssh-tunnel/` | ⬜ 待做 | — |
| Lab 03 | 软链原子发版 + `systemd` 托管 + 坏包探活自动回滚 | `lab03-atomic-deploy/` | ⬜ 待做 | — |
| Lab 04 | 20 万行模拟日志流式提取 MDC TraceId 与恶意 IP Top 5 | `lab04-log-mining/` | ⬜ 待做 | — |
| Lab 05 | 制造 `(deleted)` 幽灵大文件并用 `/proc/<PID>/fd` 无损归还空间 | `lab05-ghost-fd/` | ⬜ 待做 | — |
| Lab 06 | Java 死循环线程 `top -Hp` → `0xnid` → `jstack` 与 `/proc` 七刀 | `lab06-cpu-proc/` | ⬜ 待做 | — |
| Lab 07 | Cgroups v2 `MemoryMax` 触发 `Exit 137` 与 `dmesg` 尸检 | `lab07-oom-cgroup/` | ⬜ 待做 | — |
| Lab 08 | `curl -w` 四段耗时解剖与 `strace` 透视黑盒系统调用 | `lab08-strace-curl/` | ⬜ 待做 | — |
| Lab 09 | 极简容器宿主机 `nsenter -t PID -n` 跨命名空间查端口抓包 | `lab09-10-container-net/` | ⬜ 待做 | — |
| Lab 10 | Docker `-p` 绕过 UFW 验证与 `-p 127.0.0.1:` 保命绑定 | `lab09-10-container-net/` | ⬜ 待做 | — |

---

## 4. 历史卡点、脚本错题与笔记反哺记忆池

> 每次由 Antigravity 根据伴学 Gemini 的交接指令单追加；新开对话时，伴学 Gemini 须抽查下方「待复测薄弱点」。

| 日期 | 涉及章节 / Lab | 暴露的难点 / `.sh` 脚本 Bug / 终端报错 | 归因分类（认知盲区 / 环境特例） | 已执行的反哺落点 | 下次是否需抽查 |
| :---: | :--- | :--- | :---: | :--- | :---: |
| 2026-12-10 | 体系初始化 | 建立三轨路线、三级盲区熔断协议与双 AI 闭环 | 架构基线 | `95-学习指南` & 本文件 | — |

---

## 5. 双 AI 协同交接单标准协议（Gemini 产出 → Antigravity 执行）

当一轮伴学结束时，伴学 Gemini 必须严格按以下 Markdown 代码块格式输出交接指令单，供用户一键复制发给 Antigravity：

```markdown
【02-Linux 伴学反哺与进度同步指令单】
1. 本轮学习范围与进度变更：
   - 当前轨道：<轨道 A / B / C>
   - 章节状态更新：<如：01 章 -> 待复习；03 章 -> 学习中>
   - Lab 与脚本验收更新：<如：Lab 01 (lab01-server-init/init.sh) -> ✅ 已在 Ubuntu 26 云服务器跑通>
   - 下次开局断点：<精确到下次新对话第一件事做什么>

2. 本轮遇到的难点、脚本 Bug 与终端报错汇总：
   - [卡点 1] <现象/报错原文脱敏> -> <根因剖析> -> <用户最终如何修通的>
   - [卡点 2] ...

3. 指定 Antigravity 执行的笔记反哺动作（遵循 02-SPEC v0.32）：
   - [改章节深化块] 在 `<精确章节文件名>` 的 `<第 X 节>` 合并/新增 `> [!important] 🟠 个人深化精读`：<具体要写入的防坑/原理洞察>（并同步追加该章末尾 `## 📝 复习记录`）
   - [补速查/踩坑] 在 `99-速查表-Linux.md` 或 `<章节踩坑表>` 补充：<一行命令或反模式>（无则填“无”）
   - [记环境现场] 在 `06-Setup/04-LinuxEnv/` 记录特定机器环境排障：<现象/根因/命令/恢复步骤>（无则填“无”）
   - [更进度中枢] 将上述进度变更与待抽查薄弱点同步写入 `305-Linux/02-Linux/CLAUDE.md` 第 3、4 节，并运行 `qa_obsidian.py` 校验 0 错误。
```
