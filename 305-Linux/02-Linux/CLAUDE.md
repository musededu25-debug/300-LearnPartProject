# 305-Linux/02-Linux · 工程路由与 W4 部署边界（薄指针）

> **🛑 战略裁剪护栏**：知识库偏资深 SRE 的深水区章节（`32~43` 内核七刀、`nsenter`、手搓虚拟网桥等）**已战略冻结**！本目录仅服务于 **W4 阶段「OS 概念 → Java 上线最常用 15 命令（SSH 免密、`3307` 隧道、查进程/端口/日志/权限）+ Docker Compose 部署 `306-Projects/techbrain`」**。
> - **全局伴学启动与实时进度台账** → 统一收归仓库根目录 `COACH.md` 与 `PROGRESS.md`（本子目录不再单独维护进度与教练卡）。
> - **Linux 知识体系与靶场题干** → Obsidian 库 `01-learn/05-Tools/02-Linux/00-INDEX-Linux.md`。

---

## 实验脚本仓目录结构与安全红线

1. **目录按需建立**：`lab01-server-init/`、`lab02-ssh-tunnel/` 等仅在 W4 实际用到的部署场景按需归档。
2. **换行符与凭据红线**：
   - `.gitattributes` 已强制锁死 `*.sh` / `*.service` / `*.conf` 为 `LF` 换行符（防 Windows `CRLF` 传上 Linux 报 `bad interpreter`）；
   - `.gitignore` 已屏蔽 `.env` / `*.pem` / `*.key` / `*.log`——**严禁在脚本或文档中硬编码真实云服务器公网 IP、SSH 私钥、数据库密码或 API Key**。
3. **运行环境分工**：Windows 在 **WSL2 Ubuntu 26.04** 原生 `ext4` 目录运行；Mac `ssh` 连 **Ubuntu 26.04 云服务器**运行。
