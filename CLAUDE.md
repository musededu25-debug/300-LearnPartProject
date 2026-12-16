# CLAUDE.md · Claude Code 环境适配薄指针

> **单一真理源（SSOT）声明**：本仓库完整的模块导航表、冷启动协议、`COACH.md` 伴学路由、Obsidian 知识库双端路径与 Java CleanCode 规范已全部统一维护在同目录 **[`GEMINI.md`](./GEMINI.md)** 中（严禁在此维护第二份副本）。
>
> **AI 冷启动第一步**：若当前客户端未自动加载 `GEMINI.md`，请**立即先读取同目录 `GEMINI.md`**，再按需进入目标子模块！

---

## Claude Code 专属本机初始化（每台新机器执行一次）

技能源目录为 `.agents/skills/`（随 Git 同步），Claude Code 仅扫描 `.claude/skills/`（`.claude/` 已在 `.gitignore` 忽略），首次克隆后建立目录链接并重启会话即可生效：

- **Windows**（仓库根目录执行，目录联接无需管理员权限）：
  ```powershell
  cmd /c mklink /J ".claude\skills" ".agents\skills"
  ```
- **macOS**：
  ```bash
  mkdir -p .claude && ln -s ../.agents/skills .claude/skills
  ```

## 本机工具补充路径（Windows）

- **Obsidian CLI**：`A:\01-home\200-AppHome\Markdown\01-obsidian\home\Obsidian.com`（需在 Obsidian `设置 → 通用 → 高级` 开启 CLI；未启用时直接按文件系统路径读写知识库，不阻塞工作）。
- **Defuddle 网页提取**：未全局安装，按需执行 `npx -y defuddle parse <url> --md`。
