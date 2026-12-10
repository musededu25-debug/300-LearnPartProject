# 305-Linux/02-Linux · 工程路由与目录规范（薄指针）

> **单一职责解耦约定（严禁多处重复维护同一张表）**：
> 1. **查/改个人实时学习进度、Lab 状态与错题销号台账** → 唯一入口：`305-Linux/02-Linux/PROGRESS.md`
> 2. **伴学 Gemini 教练系统指令与下课交接单标准模板** → 唯一入口：`305-Linux/02-Linux/GEMINI-COACH.md`
> 3. **Linux 知识体系正文、非线性路线与 10 大实验题干** → 唯一入口：Obsidian 库 `01-learn/05-Tools/02-Linux/`（macOS: `/Users/m/Home/200-MarkdownHome/version_2/01-learn/05-Tools/02-Linux`；Windows: `A:\01-home\200-MarkdownHome\01-\obsidian_version2\01-learn\05-Tools\02-Linux`）

---

## 实验脚本仓目录结构与安全红线

1. **目录结构**：按 `97-练习路线` 分建 `lab01-server-init/`、`lab02-ssh-tunnel/`、`lab03-atomic-deploy/` … `lab09-10-container-net/`。
2. **换行符与凭据红线**：
   - `.gitattributes` 已强制锁死 `*.sh` / `*.service` / `*.conf` 为 `LF` 换行符（防 Windows `CRLF` 传上 Linux 报 `bad interpreter`）；
   - `.gitignore` 已屏蔽 `.env` / `*.pem` / `*.key` / `*.log` / `*.hprof`——**严禁在代码或文档中硬编码真实云服务器公网 IP、SSH 私钥、数据库密码或 API Key**。
3. **三机运行分工**：Windows 在 **WSL2 Ubuntu 26.04** 原生 `ext4` 目录（如 `~/01-home/`）运行；Mac 一律 `ssh` 连 **Ubuntu 26.04 云服务器**运行（不在 macOS BSD 终端硬跑 Linux 内核命令）。
