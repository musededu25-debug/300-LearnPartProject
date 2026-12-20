---
name: git-sync
description: Execute safe, atomic dual-repo (code repo + Obsidian vault) Git preflight scanning, noise restoration, secret/public-IP blocking, commit splitting, rebase pull, and push. Auto-activate whenever the user asks to commit, sync, or push changes.
---

# Git-Sync · 双仓原子提交、噪音净化与密钥防泄密工作流

> **省 Token 最佳实践（用完即关 · 无需 `/compact`）**：Git 提交是 100% 无状态任务，推荐每次收工**新开一个空白轻量对话框**发送 `提交修改并推送`，推完直接关闭该窗口（0 历史上下文计费，比长驻窗口反复 `/compact` 更省额度、更干净）。

---

## Step 1：一键运行双仓预检脚本（替代多轮零散命令）

先按当前系统**黑盒直接运行**随仓库同步的零依赖预检脚本（自动识别 Win `python` / Mac `python3` 与双仓默认路径；**严禁 `read_file` 分析 `git_preflight.py` 或 `qa_obsidian.py` 脚本源码**，直接消费终端结构化输出即可）：

```bash
python .agents/skills/git-sync/scripts/git_preflight.py
```

**阻断熔断铁律（脚本退出码 `2` 时立即暂停！）**：
- 若输出含 **`[SECRET_ALERT]`**（命中 `sk-` / `ghp_` / `AKIA` / `LTAI` / `AIza` / `PRIVATE KEY`、硬编码密码/Token 字段、或非内网/非示例的真实**公网 IPv4**）→ **严禁暂存提交**，立即展示脱敏命中行并询问用户！
- 若输出含 **`[ASK_USER_FILE]`**（如 `temp/`、`未命名.md`、0 字节空文件、`>2MB` 大二进制）→ **先停下询问用户**保留、忽略还是删除，严禁擅自入库或擅自删除用户草稿！

---

## Step 2：安全清理纯噪音，严防 `git restore` 误伤真代码

- 仅针对预检标记为 **`[NOISE]`**（0 实质字符差异的纯 `CRLF`、纯表格空格误触、`.obsidian/graph.json` 缩放抖动）且核对 `git diff -w` 确无业务改动的文件执行 `git restore <file>`。
- **红线**：对任何含实质字符增删的 `.java` / `.md` / `.sh` / `.yml` 文件，**绝对禁止未经用户允许执行 `git restore` 或 `clean -fd`**。

---

## Step 3：深读实质 Diff、理清文件关联并按历史风格精准起名

> **严禁只看文件名盲猜起名！** 预检脚本只负责替你省掉“排噪音、查密钥”的机械活，**理解改动语义与跨文件关联必须由 AI 阅读真实 Diff 完成**：

1. **对齐历史风格与今日上下文**：先看 `git log -n 5 --oneline` 延续仓库既有命名颗粒度；若 `PROGRESS.md` 或主题 `00-INDEX-*.md` 有变动，优先读其 diff 快速把握今日学习/开发主线。
2. **精读实质 Diff 与跨文件关联聚类**：
   - 对所有实质变更文件读取 `git diff` 核心变更块（新增大章节读章首摘要、小节地图与索引变更；代码文件读完整逻辑与单测 diff），搞清**「具体改了什么逻辑/知识点、为什么改」**；
   - **按语义关联拆组（一个 commit 只做一件事，关联文件不拆散、无关模块不混装）**：例如「某道题的题解类 + 对应 JUnit 单测」合为 1 个 commit；「同一专题新增章节 + 对应 `00-INDEX` 登记」合为 1 个 commit；不同科目或「架构规范修改 vs 业务代码练习」必须拆成独立 commit，严禁裸跑 `git add -A`。
3. **高信息量命名契约**（拒绝“更新文件/修改代码”空话，精确到具体类名、机制或章节核心）：
   - **代码仓**：`<type>(<scope>): <动词开头≤50字具体语义摘要>`（`type`: `feat/fix/refactor/test/docs/build/chore`；`scope`: `techbrain/springboot/ds/mysql/linux/spring/repo`；多文件复杂改动附简明 body 说明关联）。
   - **笔记仓**：`<type>(<scope>): <动词开头≤50字具体语义摘要>`（`type`: `docs/fix/refactor/feat/chore`；`scope`: `meta/myself/algorithms/setup/<topic>`；若改了笔记或索引，暂存前跑 `qa_obsidian.py <变动目录> --fix` 确保 0 错误）。
4. 每组依次执行：`git add <精准路径清单>` → `git diff --cached --name-only` 复核无误夹带 → `git commit -m "..."`。

---

## Step 4：先同步远端再推送 & 终态汇总

1. **同步与推送**：有本地新提交的仓执行 `git pull --rebase origin main` 后 `git push origin main`（若代码仓配置了 GitHub 第二远端或双 `pushurl` 以维护 60 天绿墙，确保两端均推送成功；笔记仓**仅推私有远端**）；无本地提交的仓执行 `git pull --ff-only origin main`。遇冲突或网络阻断立即停止汇报。
2. **终态验收**：双仓分别执行 `git status -sb` 与 `git log -n <N> --oneline` 确认干净对齐 `origin/main`，向用户简明汇报：**① 还原了哪些噪音；② 双仓各自推送的 commit hash 与摘要**。
