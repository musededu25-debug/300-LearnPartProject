---
name: system-gc
description: Audit, deduplicate, and evolve the dual-repo learning & Obsidian knowledge base architecture, meta specs, and note templates without bloat. Auto-activate whenever the user asks to review/optimize system architecture, prune or update governance rules, check cross-repo consistency, or upgrade note templates.
---

# System-GC · 双仓架构熵减体检与反膨胀演进技能

> **同步机制**：本技能存放在代码仓 `.agents/skills/system-gc/SKILL.md`（随 Git 同步至 Windows 与 macOS 双端），日常占 0 正文 Token，当用户提出「审核/优化系统架构、精简规范、升级笔记模板」时自动语义唤醒。

## 1. 启动第一步：跑确定性 `--doctor` 体检（严禁盲扫全库）

先识别当前系统路径：
- **Windows**：知识库 `VAULT = A:\01-home\200-MarkdownHome\01-\obsidian_version2`，用 `python`
- **macOS**：知识库 `VAULT = /Users/m/Home/200-MarkdownHome/version_2`，用 `python3`

立即执行确定性体检脚本获取客观水位（不扫描 `target/`、`.idea/` 或历史归档目录）：
```bash
python <VAULT>/00-Meta/scripts/qa_obsidian.py <VAULT>/00-Meta --doctor --code-repo <代码仓根路径>
```

## 2. 架构演进四大铁律（对抗大模型「加法偏见」）

1. **保护知识笔记正文深度，仅对「AI 规则文件」设硬行数封顶**：
   - **绝对红线**：`01-learn/` 与 `07-Algorithms/` 下的**知识笔记正文永远不设总行数上限**！严禁为了省行数删减可运行代码、原理解析或推导步骤。
   - **规则文件硬上限（一进一出）**：`GEMINI.md ≤ 105 行`、`COACH.md ≤ 85 行`、`PROGRESS.md ≤ 95 行`、`05-WRITER-CARD.md ≤ 65 行`、`06-NOTE-DISPATCH.md ≤ 90 行`、`07-SkillRadar.md ≤ 115 行`、`02-SPEC.md ≤ 295 行`。任何规则文件想新增 1 条规范，必须同步合并或淘汰旧冗余表述，**严禁总行数越界**。
2. **脚本左移（Linter over Prompt）与内联防坑护栏**：
   - 凡机器可检的规则（排版配对、断链、Frontmatter、忽略凭据、死路径），一律写进 `qa_obsidian.py` 或 `.gitignore`（占 0 Prompt Token），不在文档写长篇说教。
   - 必须写进文档的经验教训，用 `（防 <具体坑点>）` 15 字内联在现行条款末尾；**严禁在任何规范或画像文件中恢复按日期追加的 Changelog / 探测流水账**（版本历史交由 `git log`，`07-SkillRadar.md` 与 `PROGRESS.md` 一律原地覆写最新状态）。
3. **严禁新建中间商规范文件**：
   - 全系统只保留 **2 个用户投喂入口**：建新笔记认 `VAULT/00-Meta/06-NOTE-DISPATCH.md`（必经「先讨论架构定 `00-INDEX` → 确认后再出 `Batch` 指令」双闸门）；日常伴学与攒单改笔记认代码仓根 `COACH.md` + 唯一根 `PROGRESS.md`。禁止在子目录复活 `GEMINI-COACH.md`、子目录 `PROGRESS.md` 或独立 Git 讲义。
4. **笔记模板「向前兼容 · 懒加载演进」**：
   - 升级 `00-Meta/03-Templates/chapter.md` 时，同步对齐 `05-WRITER-CARD.md` 并跑通 `qa_obsidian.py 00-Meta`（确保 `errors=0, warns=0`）。
   - **新笔记用新模板，老笔记绝不批量返工重写**：存量章节仅在日常伴学通过 `PROGRESS.md`「待反哺笔记问题池」触发改笔记指令时按需局部升级。
