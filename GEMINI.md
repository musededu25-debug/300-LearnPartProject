# 300-LearnPartProject · 项目指南与全局上下文协议（代码仓唯一 SSOT）

本仓库是个人编程学习、算法刷题与主战全栈项目总库（当前核心：**Java 后端 / Spring Boot 4 / Spring AI 全栈演进 + Hot 100 算法唤醒**），配套独立的 Obsidian 知识库沉淀体系化笔记。

---

## 1. 新对话冷启动与伴学总控协议（省额度、禁全扫）

开启新对话后，严格按以下顺序按需加载上下文，**严禁全库扫描**：

1. **工程定位**：先看下方「模块导航表」，按当前任务只读对应子目录的 `CLAUDE.md`（代码仓内部互引一律使用**仓库根相对路径**，禁止硬编码本机盘符路径）。
2. **伴学与日常学习总控（LearningOS 必走路由）**：
   - 凡涉及「今日学习 / 代码带练 / 新开模块 / 生成笔记修改指令 / 周复盘」，统一走根目录 **`COACH.md`** 路由：只读根目录唯一 **`PROGRESS.md`** + 按需**局部跳读**知识库 `02-myself/07-SkillRadar.md`（只读第 1 节全局护栏 + 当天对应科目的单个 `### [科目]` 小节，严禁通读无关科目；**强制按两段式 `L1→L4` 自适应脚手架施教**）。
   - **进度单点写入与笔记反哺攒单（DRY）**：平日伴学**只原地覆写根目录 `PROGRESS.md`**（含次日 2 分钟点火步、活跃错题池、以及学习中暴露的「📝 待反哺笔记问题池」）并原地覆写对应科目 `07-SkillRadar.md` 快照（**零日期流水账**）；攒够问题后按需生成新窗口改笔记指令批量打补丁并同步 Obsidian `status`。
3. **禁止扫描目录**：`target/`、`.idea/`、`.mvn/`、`node_modules/`、历史归档目录（`001`–`004`、`009`），以及与当前任务无关的其他子工程。

---

## 2. 项目结构与子工程导航

| 目录（相对仓库根） | 状态 | 说明 | 详细入口 |
| :--- | :---: | :--- | :--- |
| `306-Projects/techbrain/` | 🟢 主战全栈项目 | **唯一演进主战项目 TechBrain**（W2 启动：`backend/` Boot 4 + Spring AI、`frontend/` AI 托管 Vue 3、`deploy/` Docker + Nginx，与玩具 demo 隔离且共享 GitHub 绿墙） | `306-Projects/techbrain/CLAUDE.md` |
| `303-Java/010-SpringBoot/` | 🟢 框架基础靶场 | Spring Boot 4 基础章节与 W1 JavaSE 集合/Stream 强化靶场（JDK 21，`demo1~3`；W2 起综合实战收归 `306-Projects/techbrain`） | `303-Java/010-SpringBoot/CLAUDE.md` |
| `303-Java/007-CS/001-dataStructure/` | 🟢 持续刷题 | 手写数据结构与 LeetCode Hot 100 题解（JDK 21，单模块 Maven + JUnit Jupiter） | `303-Java/007-CS/001-dataStructure/CLAUDE.md` |
| `305-Linux/02-Linux/` | 🟡 部署按需 | Linux 云服务器加固与部署脚本仓（**深水区 SRE 专题已战略冻结**，仅服务 W4 Java/Docker 上云核心命令） | `305-Linux/02-Linux/CLAUDE.md` |
| `303-Java/008-spring_springBoot_v2/` | 📦 阶段留档 | 纯 Spring 7 核心机制实验存档（后续 AOP/事务实战统一在 `techbrain` 落地，仅复习查阅） | `303-Java/008-spring_springBoot_v2/CLAUDE.md` |
| `303-Java/006-Mybatis/heima/` | 📦 阶段留档 | 早期黑马 MyBatis 基础练习（JDK 17 存档；后续多表实战统一在 `techbrain` 落地） | `303-Java/006-Mybatis/heima/CLAUDE.md` |
| `303-Java/005-SpringMVC/heima/` | ✅ 已完结 | 早期黑马 SpringMVC 练习（JDK 17 + Tomcat 11 存档，保留复习） | `303-Java/005-SpringMVC/heima/CLAUDE.md` |
| `303-Java/001`–`004`、`009-tools` | 📦 历史归档 | 早期 JavaSE / JavaWeb / Maven / 旧 Spring 归档，非明确点名不翻阅 | — |
| `301-HTML`、`302-CSS`、`304-Mysql`、`305-Linux/01-OS` | 📦 独立练习 | 随堂 SQL/OS 基础练习目录（前端已战略免修交由 AI 托管），仅明确提及时进入 | — |

### 通用协作、环境与编码规范

- **交流与施教**：全程中文交流与中文注释；先讲「为什么」再讲「怎么写」；练习与项目核心后端代码不代写答案，按 `07-SkillRadar.md` 匹配 `L1`（极简基本功单点带敲 → 复合场景）→ `L2`（给导包架子填 `TODO`）→ `L3`（查表独立写）→ `L4`（90 秒一面追问）。
- **通用环境与凭据安全**：本机装有 JDK 21/25/27，新工程统一按 **JDK 21** 编译；Maven 3.10；远端 MySQL 经本机 **`127.0.0.1:3307`** 转发（不是 3306）。**一切数据库密码、云服务器 IP、密钥与 API Key 只放本地 `application-local.yml` / `jdbc.properties` / `.env`（根 `.gitignore` 已屏蔽），仓库仅允许提交 `*.example`**。
- **Git 提交契约**：格式 `<type>(<scope>): <动词开头≤50字中文摘要>`（`type`: `feat/fix/refactor/test/docs/build/chore`；`scope`: `techbrain/springboot/ds/mysql/linux/spring/repo`）；一次提交只做一件事，先 `git status` 按模块精准暂存（严禁裸跑 `git add -A` 混入凭据或构建产物）；伴学对话收工无需 AI 执行 `git commit/push`。
- **Java 编码与注释红线（薄指针，SSOT 见知识库 `01-learn/04-CS/07-CleanCode/99-速查表-CleanCode.md` 与 `03-注释规范与自文档化代码.md`）**：
  - **命名**：见名知意，集合复数、Map 用 `valueByKey`、布尔正向 `is/has/can`（POJO 字段不加 `is`），禁魔法值与数字后缀；测试方法统一 `动作_when场景_预期结果` + AAA 分段；
  - **注释时机与四模板**：**编写代码时或写完提交前必检并补齐中文注释**——代码自解释 What/How，中文注释只写 **Why（意图/权衡/顺序依赖）**、**契约 Javadoc**（公共类/Service/工具类首句摘要 + `<p>` 约束 + 固定顺序 `@param → @return → @throws`；`record` 用顶层 `@param` 标字段语义/单位/约束；简单 Getter 与未变契约的 `@Override` 豁免）、**高危警示**（`// WARNING:` 标注并发/`ThreadLocal`/代理/阻塞风险）及**带人带期 TODO**（`// TODO(人, YYYY-MM-DD): ...`）；严禁复述语法废话、空壳 `@author`、`// ====` 位置分割线与注释死代码；
  - **函数与异常**：单一职责 + 卫语句早返回（嵌套 `≤ 3` 层），`3+` 参数用 `record` 封装；不吞异常、空集合返 `List.of()`、单值可空返 `Optional`、`ThreadLocal` 必在 `afterCompletion`/`finally` 清理；业务类统一 `private final` 构造器注入，禁 `System.out.println`。

---

## 3. Obsidian 知识库路径与省额度读写协议

### 知识库唯一根路径映射（按当前系统取路径）

- **macOS**：`/Users/m/Home/200-MarkdownHome/version_2`
- **Windows**：`A:\01-home\200-MarkdownHome\01-\obsidian_version2`
- **旧库（只读参考，按需迁移）**：`/Users/m/Home/200-MarkdownHome/通用/100-编程相关/102-学习笔记/`

### 读取与写作协议（严禁全库扫描）

1. **查笔记走两级路由**：`00-Meta/01-INDEX.md`（「主题直达」）→ 只读命中的 `00-INDEX-*.md` → 确需细节或修改时才读具体章节正文；搜索优先用 `grep -l` 或按文件名收窄，**禁止 `cat` 整个目录或批量通读章节**。
2. **写/改笔记规范分层**：
   - **开新课 / 批量分阶段建档派单**：统一走 `00-Meta/06-NOTE-DISPATCH.md`（强制先讨论架构并更新 `00-INDEX-<Topic>.md`，确认合理后再切分 `Batch 1 ~ N` 新窗口执行指令）。
   - **日常写手 / 定制补丁修改**：直接读 `00-Meta/05-WRITER-CARD.md`（极简红线卡）+ 按需参考 `00-Meta/03-Templates/chapter.md`，写完必跑固化词法质检：`python 00-Meta/scripts/qa_obsidian.py <目标目录或文件> --fix`（**所有 `.py` 质检/预检脚本一律当黑盒 CLI 直接运行，严禁 `read_file` 分析脚本源码**；严禁手写跨对贪婪正则改 `**`；**知识笔记正文绝不设总行数上限，绝不缩写可运行代码**）。
   - **新增顶层域 / 体系规则变更**：主 Agent 才读唯一真理源 `00-Meta/02-SPEC.md`。
   - **算法刷题笔记（「专题母题制」）**：一遍顺过的常规/简单题**免建单题 `.md`**（代码与思路注释留 `001-dataStructure`，仅在 `07-Algorithms/NN-专题/00-INDEX-<专题>.md` 表格记 1 行）；仅卡壳题、经典母题与需二刷错题建独立 `LCxxxx-题名.md` 贴核心 `Solution` 方法。
3. **笔记质量优先与静默自省**：深度、可运行代码与权威核验绝不打折；重原理核心章按满配标准（权威外链 + 分级习题），工具实操/伴学增量章聚焦最小可运行代码、速查与踩坑（拒绝为凑外链或选择题指标硬注水）。

---

## 4. 项目 Skills 按需触发规则（`.agents/skills/`）

日常修改标准章节直接遵循 `05-WRITER-CARD.md` + `qa_obsidian.py`，**无需每次前置重读通用 `obsidian-markdown` skill**；仅在以下特定场景按需触发对应 skill：

| 场景 | 按需调用的 Skill | 备注 |
| :--- | :--- | :--- |
| 使用生僻 Obsidian 专属语法（复杂块嵌入/特殊属性） | `obsidian-markdown` | 常规章节排版以 `05-WRITER-CARD.md` 为准 |
| 创建 / 编辑 `.base` 数据库视图文件 | `obsidian-bases` | 表格/筛选/公式视图（如 `00-Dashboard.base`） |
| 创建 / 修改 `.canvas` 白板与流程图 | `json-canvas` | 节点与连线 JSON 规范 |
| 从外部网页提取干净 Markdown 进笔记 | `defuddle` | `npx -y defuddle parse <url> --md`，勿手抄网页 |
| 命令行调用 Obsidian 客户端能力 | `obsidian-cli` | 未启用 CLI 时不阻塞，直接走文件系统路径读写 |
| 双仓 Git 提交、噪音还原、密钥/公网 IP 拦截与推送 | `git-sync` | 内置 `git_preflight.py` 预检拦截敏感凭据与草稿，按模块拆单原子提交（随 Git 双端同步） |
| 审核 / 优化双仓架构、规范减负与模板升级 | `system-gc` | 自动运行 `--doctor` 体检，强制执行「一进一出」防规则膨胀（随 Git 双端同步） |
| 检索扩展新技能 | `find-skills` | 需要新能力时检索可用技能 |
