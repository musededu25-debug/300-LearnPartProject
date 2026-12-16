# 306-Projects/techbrain · TechBrain 全栈演进主战项目工程路由

> **定位**：贯穿 8 周冲刺与双段实习投递的**唯一演进主战全栈项目**（结构化知识库 RAG 与智能伴学评测 Agent 平台）。与 `303-Java/010-SpringBoot` 中的随堂基础练习（`demo1~3`）物理隔离，同时共享同一 Git 仓库的连续提交记录，便于简历直接挂载干净的项目目录链接。

---

## 1. 标准全栈目录结构（W2 起渐进长出）

```text
306-Projects/techbrain/
├── CLAUDE.md                 # 本文件：工程结构、安全护栏与双端文档指针
├── README.md                 # 面向面试官的项目门面文档（架构图、核心亮点、在线演示与评测数据，W7 定稿）
├── backend/                  # Java 后端工程（Spring Boot 4.1.3 + Spring AI + JDK 21 + MyBatis/MP + Redis + pgvector）
├── frontend/                 # Vue 3 流式 SSE 对话与知识库工作台（AI 托管生成，供前后端联调上线）
└── deploy/                   # 云服务器上线编排（Dockerfile、docker-compose.yml、nginx.conf、初始化 SQL）
```

## 2. 核心关联指针（SSOT，不在此重复维护进度表）

- **架构演进蓝图与表结构设计**：Obsidian 知识库 `01-learn/07-Projects/01-TechBrain/01-TechBrain架构与演进蓝图.md`
- **实时开发/伴学进度、错题与待反哺笔记池**：仓库根目录唯一 `PROGRESS.md` 及伴学总入口 `COACH.md`
- **Java 编码与注释规范**：Obsidian 知识库 `01-learn/04-CS/07-CleanCode/99-速查表-CleanCode.md`

## 3. 安全与工程红线

1. **凭据零入库**：远端 MySQL（本机隧道 `127.0.0.1:3307`）、Redis、PostgreSQL `pgvector`、云服务器 IP 及大模型 API Key 一律放入 `backend/src/main/resources/application-local.yml` 或 `deploy/.env`（根 `.gitignore` 已全局屏蔽），仓库内只提交脱敏的 `application-local.yml.example` / `.env.example`。
2. **包名与编码基线**：后端根包统一 `com.fufu.techbrain`；强制 JDK 21、`jakarta.*`、JUnit 6（`@MockitoBean` / `spring-boot-starter-webmvc-test`）、`private final` 构造器注入、卫语句早返回与中文 Why 注释。
