# PROGRESS · Spring Boot 4 学习实时进度、子模块验收与错题销号台账

> **单一真理源（SSOT）**：本文件专门记录你的 Spring Boot 4 实时学习进度、Maven 子模块验收状态，以及「代码坏味道 / 原理错题销号台账」。
> - **伴学前**：Gemini 读取本文件自动接续上次断点并抽查下方未销号条目；
> - **伴学后**：把 Gemini 生成的交接单发给 Antigravity，自动更新本文件与 Obsidian 笔记 `status`。

---

## 1. 当前作战坐标与下次开局第一件事

- **当前激活轨道**：`W1 地基补齐与手感唤醒轨`（详见 Obsidian `02-Goals.md` 与 `07-SkillRadar.md`）
- **当前脚手架档位**：`🟢 L1 领航带敲档 → 🔵 L2 骨架挖空档`（严禁跨级纯盲敲硬拔！）
- **🔥 明日/下次开机「2 分钟无脑点火第 1 步」（海明威点火口）**：
  1. **零思考热身（2 分钟）**：打开终端进入 `303-Java/010-SpringBoot`，敲 `mvn -pl fufu-springboot-demo1 test` 先看一眼现有测试跑出绿条热手；
  2. **L1 破冰收尾 `03` 章（25 分钟）**：由教练直接给出 `HelloControllerSliceTests` 的完整 `import static` 架子（只留 2 个核心 `@MockitoBean` / `given` 空位给你填），轻松跑绿 `@WebMvcTest` 把第 `03` 章销号；
  3. **衔接 W1 核心补课**：花 1.5 小时用 L1 小实验吃透 **Java Lambda / Stream 四大常用操作**，随后领取 **MySQL 多表联查 + 事务 + 索引精选视频挑食单**（连 `127.0.0.1:3307` 实敲 SQL，为 W2 开启 `fufu-techbrain-backend` 打牢数据库地基）。

---

## 2. 章节掌握度与 Maven 子模块验收总表

### A. 10 篇正文章节进度（严格同步 Obsidian 笔记 `status`）

| 轨道 | 章号 | 章节名称 | 状态 | 进度明细与实操备注 | 更新日期 |
| :---: | :---: | :--- | :---: | :--- | :---: |
| **A** | `01` | Spring Boot 快速入门与起步依赖 | 🟢 待复习 | `fufu-springboot-demo1` 已跑通启动类、分层、`mvn test` 与 Fat Jar | 2026-11-25 |
| **A** | `02` | 配置体系、YAML 数据绑定与多环境 | 🟢 待复习 | `demo1`/`demo2` 已跑通 YAML + `record` + `@ConfigurationPropertiesScan` + `@Value` | 2026-11-25 |
| **A** | `03` | Spring Boot 测试：JUnit 6 与切片测试 | 🟡 学习中 | `demo1` 已有 `@SpringBootTest`；概念已通读，**待补跑 `webmvc-test` + `@WebMvcTest` + `@MockitoBean`** | 2026-12-11 |
| **A** | `04` | 数据访问：整合 MyBatis、数据源与 SSM 实战 | ⏳ 未开始 | 下一章目标：新建 `fufu-techbrain-backend` 演进主工程，连 `127.0.0.1:3307` + `@Transactional` | 2026-12-14 |
| **A** | `06` | Web 实战：参数校验、全局异常、JWT 与 ThreadLocal | ⏳ 未开始 | 重点独立手写分组校验、`@RestControllerAdvice`、`HandlerInterceptor` + `afterCompletion` 清理 | 2026-12-11 |
| **A** | `07` | 工程集成：文件上传 OSS、Redis 令牌失效与部署 | ⏳ 未开始 | 重点跑通 Redis 令牌主动失效与 Fat Jar / `systemd` / Docker 分层打包 | 2026-12-11 |
| B | `09` | 企业级 Web 工程能力：OpenAPI、异步、定时与缓存 | ⏳ 未开始 | 项目期触发：有界 `@Async` 线程池、`TaskDecorator`、缓存与 `SseEmitter` 流式 | 2026-12-11 |
| B | `10` | 生产可观测性与安全防线：Actuator、MDC 与权限框架 | ⏳ 未开始 | 上线加固期触发：独立管理端口、MDC 透传、`graceful` 优雅停机、Security 7 边界 | 2026-12-11 |
| C | `05` | 自动配置原理、第三方 Bean 注册与自定义 Starter | ⏳ 未开始 | 面试期触发：手写 `AutoConfiguration.imports` 现代 Starter + `--debug` 报告验真 | 2026-12-11 |
| C | `08` | Spring Boot 启动流程与核心源码面试篇 | ⏳ 未开始 | 面试期触发：`SpringApplication.run()` 三断点追踪 + 8 大扩展点串讲 | 2026-12-11 |

### B. Maven 子模块实操与验收进度

| 轨道 | 子模块名 | 对应章节 | 状态 | 落地代码与验证记录 |
| :---: | :--- | :---: | :---: | :--- |
| **A** | `fufu-springboot-demo1` | `01` / `02` / `03` | 🟢 基础通过（待补切片测试） | 已含 `FufuBootDemo1Application`、`HelloController`、`InfoController`、`HelloService`、`EnterpriseProperties`、`application.yml` 与基础 `@SpringBootTest` |
| **A** | `fufu-springboot-demo2` | `02` / `03` | 🟢 基础通过（待补切片测试） | 已含 `StudentProperties`（`record` + `@ConfigurationPropertiesScan`）、`ProfileController`、`application.yaml` 与基础测试 |
| **A → B** | **`fufu-techbrain-backend`**<br>*(唯一演进主战骨架)* | `04` / `06` / `07` / `09` / `10` | ⬜ W1 Day3 启动 | **终结碎片 Demo**：围绕 `TechBrain` 核心业务表一路演进，串联 MySQL `3307` 事务、校验/全局异常、JWT+Redis 双令牌、缓存互斥锁、Lua 限流、异步 MDC 线程池与 SSE 流式网关，直通云服务器 Docker 上线 |
| C | `fufu-greeting-spring-boot-starter` | `05` / `08` | ⬜ 面试期按需建 | 2 月开投后二刷源码期手写 Boot 4 现代 Starter 并本地 `mvn install` 验真 |

---

## 3. 代码坏味道 / 原理错题销号台账（连续 2 次抽查通过即销号）

> 凡是在 Code Review 中暴露的 CleanCode 坏味道（字段注入、吞异常、返回 `null` 集合、漏 `ThreadLocal.remove()`、废话注释）或 Boot 4 原理/写法失误，均记入本表；需在后续 **连续 2 次不同对话** 的开局抽查中无提示通过才允许销号。

| 编号 | 产生日期 | 关联章节 | 暴露的坏味道 / 原理卡点 | 考核方式（AI 只下达需求/场景，严禁贴代码！） | 销号进度 |
| :---: | :---: | :---: | :--- | :--- | :---: |
| **#S01** | 2026-12-11 | `03` 章 | 尚未在实机代码落位 Boot 4 切片测试拆包（`spring-boot-starter-webmvc-test`）与 `@MockitoBean` 替换旧 `@MockBean` | 要求合上笔记写出一个 Controller 的 `@WebMvcTest` + `@MockitoBean` 切片测试类并口述其与 `@SpringBootTest` 的区别 | 🔴 待抽查 (`0/2`) |

---

## 4. LearningOS 系统体感采样池（供周日自演进校准读取）

> 每次伴学结束时追加 1 行真实体感（耗时匹配度 / 需求卡颗粒度 / 口述流畅度 / 流程摩擦点），周日晚复盘后归档清理。

- `2026-12-14 [基线初始化]`：接入 `06-LearningOS v1.0`——切换为单一演进工程 `fufu-techbrain-backend`、平日原地秒更本文件免搬运、新增通关必考「90 秒面试官夺命 2 连问」。

---

## 5. 历史里程碑与已解决归档

- **2026-11-25（工程初始化 & 01–02 章过关）**：初始化 `010-SpringBoot` 多模块父工程（Spring Boot `4.1.3` / Spring `7.0.11` / JDK `21` / Tomcat `11.0.27` / JUnit `6.0.3`）；`demo1`、`demo2` 启动与 `mvn test` 全绿，实测 `GET /hello` 返回 200 并验证 Tomcat 11 中文 URL 编码规则。
- **2026-12-11（学习体系升级）**：落地 `95-学习指南` 三轨非线性路线、防打字机 20%/80% 记忆分层、三级盲区熔断协议，以及 `CLAUDE.md` / `PROGRESS.md` / `GEMINI-COACH.md` 三文件解耦闭环。
