---
name: system-gc
description: Audit, deduplicate, and evolve the dual-repo learning & Obsidian knowledge base architecture, meta specs, and note templates without bloat. Auto-activate whenever the user asks to review/optimize system architecture, prune or update governance rules, check cross-repo consistency, or upgrade note templates.
---

# System-GC · 双仓架构熵减体检与知识演进治理技能

> **同步机制**：存放于代码仓 `.agents/skills/system-gc/SKILL.md`（随 Git 同步至 Windows 与 macOS 双端），日常占 0 正文 Token，当用户提出「审核/优化系统架构、精简规范、升级模板、整理知识结构」时自动语义唤醒。

## 1. 启动第一步：跑确定性 `--doctor` 体检（严禁盲扫全库）

先识别当前端路径（Windows: `VAULT = A:\01-home\200-MarkdownHome\01-\obsidian_version2` 用 `python`；macOS: `VAULT = /Users/m/Home/200-MarkdownHome/version_2` 用 `python3`），执行客观水位巡检：

```bash
python <VAULT>/00-Meta/scripts/qa_obsidian.py <VAULT>/00-Meta --doctor --code-repo <代码仓根路径>
```

## 2. 控制面反膨胀三大铁律（对抗大模型「加法偏见」）

1. **保护知识笔记正文深度，仅对「AI 规则文件」设硬行数封顶**：
   - **绝对红线**：`01-learn/` 与 `07-Algorithms/` 下的**知识笔记正文永远不设总行数上限**，严禁为压行数缩写可运行代码或砍原理解析；
   - **规则文件硬上限（一进一出）**：`GEMINI.md ≤ 105`、`COACH.md ≤ 85`、`PROGRESS.md ≤ 95`、`05-WRITER-CARD.md ≤ 65`、`06-NOTE-DISPATCH.md ≤ 90`、`07-SkillRadar.md ≤ 115`、`02-SPEC.md ≤ 295`。新增 1 条规则必须同步合并或删除旧冗余表述，**严禁总行数越界**。
2. **脚本左移（Linter over Prompt）与零流水账**：
   - 凡机器可检项（排版配对、断链、Frontmatter、凭据忽略、`.gitattributes` 跨端 LF 锁、Skills 注册同步），一律左移进 `qa_obsidian.py` 或 `git_preflight.py`（占 0 Prompt Token）；
   - **严禁恢复按日期追加的 Changelog 或动态探测流水账**（版本历史查 `git log`；`07-SkillRadar.md` 按科目分节原地覆写；根 `PROGRESS.md` 保持滑动窗口热状态）。
3. **严守双入口极简拓扑，禁建中间商文件**：
   - 建新课 / 重铸低质旧课 / 按需扩底层新章 → 唯一入口 `VAULT/00-Meta/06-NOTE-DISPATCH.md`；
   - 日常伴学 / 改章节 `status` 与章末复习日志 / 打正文微创补丁 → 唯一入口代码仓根 `COACH.md` + 根 `PROGRESS.md`；
   - 双仓原子提交与密钥/公网 IP 拦截 → 唯一入口 `.agents/skills/git-sync/`。

## 3. 知识库渐进生长与「细胞裂变」治理法则（Evergreen Note Factoring）

1. **抑制超前过度建档（YAGNI）**：审核新主题规划时，严防 AI 一上来硬凑 15～20 章空头教材或强凑 `95~99` 五件套；工具/框架初学期只建 `01~09` 基础调用与 `11~29` 核心实战（3～6 篇）+ `99-速查表`，`31~59` 底层深水区留白待工作/面试需求驱动时再走 `06-NOTE-DISPATCH` 模式 C 单点生长。
2. **基础章折叠块「细胞裂变」巡检**：当某篇 `01~09` 基础用法章因日常不断反哺打补丁，导致章内 `> [!tip]-` / `🟠 个人深化精读` 底层源码内容过度膨胀（如单块超 130 行、喧宾夺主掩盖基础调用主干）时，指导将其**裂变抽离**为 `31~59` 深水区独立专章，原章保留 3 行白话结论与 `[[新专章]]` 链接。
3. **模板向前兼容懒演进**：升级 `chapter.md` 必须确保 `qa_obsidian.py 00-Meta` 零错误零警告；**新章用新模板，存量老章绝不批量返工重写**，仅随伴学反哺或模式 B 按需升级。
