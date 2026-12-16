# PROGRESS · Spring Boot 4 学习实时进度、子模块验收与错题销号台账

> **单一真理源（SSOT）**：本文件专门记录你的 Spring Boot 4 实时学习进度、Maven 子模块验收状态，以及「代码坏味道 / 原理错题销号台账」。
> - **伴学前**：Gemini 读取本文件自动接续上次断点并抽查下方未销号条目；
> - **伴学后**：把 Gemini 生成的交接单发给 Antigravity，自动更新本文件与 Obsidian 笔记 `status`。

---

## 1. 当前作战坐标与下次开局第一件事

- **当前激活轨道**：`W1 地基补齐与手感唤醒轨 · 路线 A（集合刷题桥接强化 -> Stream 流打通）`（准备切入 Gemini 伴学接力）
- **2026-12-16 已完成**：
  1. ✅ 看完黑马《集合进阶》全部工程挑食视频（上篇 `01–17` + 下篇 `06–10` / `19–20` / `24-集合嵌套`）；
  2. ✅ 亲手跑绿 `fufu-springboot-demo3-se` 中的 `TechBrainCollectionPracticeTest`（3 关）+ `CollectionMuscleTrainingTest`（4 道强化加练，含 L3 从空白独立手写 `List<Note> 转 Map<Long, Note>`）；
  3. ✅ 补齐刷题导向集合短板：已在 `demo3-se` 预置 `chapter_collection/CollectionAlgoBridgeDrillTest.java`（含 Part 0 两个 L1 示范 `ArrayDeque`/`PriorityQueue` + Part 1 五道渐进式 `// TODO` 刷题桥接强化题，**尚未手敲，为下一步第一优先级**）；
  4. ✅ 已生成 Obsidian 精修笔记 `01-learn/01-Language/01-JavaSE/14-函数式编程Lambda与Stream.md`，并在 `demo3-se` 预置好 `chapter_stream/StreamL1GuidedTest.java`（排在集合刷题桥接之后）；另已更新 `00-INDEX-JavaSE.md`，集合笔记 `12`/`21`/`22`/`23` 已交由另一窗口多 Agent 撰写。
- **当前脚手架档位**：**`🟢 真 L1 领航对照带敲 → 🔵 L2 梯度加练`**（重要交接提示：用户对集合工程场景已跑通但**刷题容器 API 与套路仍偏虚**，对未敲过的 `ArrayDeque`/`PriorityQueue`/Stream/`::`/`Collectors` **严禁跨级考纯盲敲**，先跑 L1 示范对照讲透，再逐关手敲并做 CleanCode Review！）
- **🔥 切入 Gemini 开机「2 分钟无脑点火第 1 步」（海明威点火口）**：
  1. **2 分钟见绿条 + 1 分钟错题闪回**：
     - 在 IDEA 打开 `303-Java/010-SpringBoot/fufu-springboot-demo3-se`，定位到 `src/test/java/com/fufu/fufuspringbootdemo3se/chapter_collection/CollectionAlgoBridgeDrillTest.java`，点击 Part 0 两个 L1 示范方法（`demo1_arrayDequeAsStackAndQueue`、`demo2_priorityQueueMinAndMaxHeap`）左边绿三角跑出 2 个绿勾，直观感受 `ArrayDeque` 栈/队列与 `PriorityQueue` 大小顶堆；
     - 顺手抽查 `#S02`（1 句话口述：为什么在增强 `for` 循环里调 `linkedList.remove(s)` 会炸 `ConcurrentModificationException`？）；
  2. **第一优先：刷绿集合刷题桥接 5 关（`CollectionAlgoBridgeDrillTest.java`，约 35–45 min）**：
     - 按顺序手敲 `testLevel1` → `testLevel5` 的 5 个 `// TODO`：① `findIntersection`（`HashSet<Integer>` 去重交集）；② `findPairIndices`（`HashMap` 单遍回看 `indexByValue`）；③ `groupAnagrams`（`char[]` 排序键 + `computeIfAbsent` + `new ArrayList<>(map.values())`）；④ `isValidBrackets`（`ArrayDeque` 括号匹配）；⑤ `topKFrequentWords`（L3 空白方法壳：`HashMap` 计数 + `List.sort` 降频/升字典序 + `subList`，注意取消 `testLevel5` 断言注释并使用 `Integer.compare` 防溢出）；
     - 跑绿后由教练做 CleanCode Review（检查命名、卫语句、`#S02` 避坑）。
  3. **第二顺位：L1→L2 动手跑绿 Stream 实操三关（`StreamL1GuidedTest.java`，约 25–35 min）**：
     - 先跑 `demo1`–`demo3` 3 个对照示范，再补全下半部分 3 个 `// TODO`（`extractLongChunkTitles`、`cleanAndDeduplicateTags`、`countChunksByTopicWithStream`）。
  4. **收官双杀（视剩余精力推进）**：
     - ① 去 `303-Java/007-CS/001-dataStructure` 拿热乎的 `HashSet`/`HashMap` 秒杀算法首胜 `LC0217`（存在重复元素）+ `LC0001`（两数之和）；
     - ② 用 L1 给好完整 `import static` 架子，25 分钟轻松跑绿 `fufu-springboot-demo1` 的第 `03` 章 `@WebMvcTest` + `@MockitoBean` 切片测试（销号 `#S01`）。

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
| **W1 补基** | `fufu-springboot-demo3-se` | JavaSE 集合 / Stream | 🟡 集合刷题强化中 | 独立 Maven 工程（Boot `4.2.0` + JDK `21`）：已完成 `TechBrainCollectionPracticeTest` + `CollectionMuscleTrainingTest`；已预置 `CollectionAlgoBridgeDrillTest`（5 关待手敲）与 `StreamL1GuidedTest`（3 关待手敲） |
| **A → B** | **`fufu-techbrain-backend`**<br>*(唯一演进主战骨架)* | `04` / `06` / `07` / `09` / `10` | ⬜ W2 Day1 启动 | **终结碎片 Demo**：围绕 `TechBrain` 核心业务表一路演进，串联 MySQL `3307` 事务、校验/全局异常、JWT+Redis 双令牌、缓存互斥锁、Lua 限流、异步 MDC 线程池与 SSE 流式网关，直通云服务器 Docker 上线 |
| C | `fufu-greeting-spring-boot-starter` | `05` / `08` | ⬜ 面试期按需建 | 2 月开投后二刷源码期手写 Boot 4 现代 Starter 并本地 `mvn install` 验真 |

---

## 3. 代码坏味道 / 原理错题销号台账（连续 2 次抽查通过即销号）

> 凡是在 Code Review 中暴露的 CleanCode 坏味道（字段注入、吞异常、返回 `null` 集合、漏 `ThreadLocal.remove()`、废话注释）或 Boot 4 原理/写法失误，均记入本表；需在后续 **连续 2 次不同对话** 的开局抽查中无提示通过才允许销号。

| 编号 | 产生日期 | 关联章节 | 暴露的坏味道 / 原理卡点 | 考核方式（AI 只下达需求/场景，严禁贴代码！） | 销号进度 |
| :---: | :---: | :---: | :--- | :--- | :---: |
| **#S01** | 2026-12-11 | `03` 章 | 尚未在实机代码落位 Boot 4 切片测试拆包（`spring-boot-starter-webmvc-test`）与 `@MockitoBean` 替换旧 `@MockBean` | 要求合上笔记写出一个 Controller 的 `@WebMvcTest` + `@MockitoBean` 切片测试类并口述其与 `@SpringBootTest` 的区别 | 🔴 待抽查 (`0/2`) |
| **#S02** | 2026-12-16 | JavaSE 集合 | ① 在增强 `for` 循环（底层 `Iterator`）内直接调用 `linkedList.remove(s)` 触发 `ConcurrentModificationException`；② 访问 `record` 属性漏写方法括号 `()`（写了 `note.id` 而非 `note.id()`，跨类访问 `private` 字段会编译失败） | 给出列表过滤场景，要求口述为何增强 `for` 内不能直接 `list.remove()` 并写出「正向装新集合 / `removeIf`」安全写法 | 🔴 待抽查 (`0/2`) |

---

## 4. LearningOS 系统体感采样池（供周日自演进校准读取）

> 每次伴学结束时追加 1 行真实体感（耗时匹配度 / 需求卡颗粒度 / 口述流畅度 / 流程摩擦点），周日晚复盘后归档清理。

- `2026-12-14 [基线初始化]`：接入 `06-LearningOS v1.0`——切换为单一演进工程 `fufu-techbrain-backend`、平日原地秒更本文件免搬运、新增通关必考「90 秒面试官夺命 2 连问」。
- `2026-12-15 [🟢绿灯满血 · 工程导向校准]`：刷完黑马《集合进阶》上篇 `01–17` 并在 `demo3-se` 建好 `collection`/`List`/`set` 用例；明确砍掉下篇重复拆条、逐行源码与随机点名器玩具题，后续手写练习全部对齐 `TechBrain` 业务数据结构与 Hot 100 高频题。
- `2026-12-16 上午 [🟢绿灯满血 · 真 L1 阶梯加练生效]`：完成集合 7 道实战方法手敲（含 L3 从零手写方法签名与 `List 转 Map`），耗时约 1.5h 踩实基础并捕捉 `#S02` 真实错题；中午落盘 `14-函数式编程Lambda与Stream.md` 与 `StreamL1GuidedTest.java`。
- `2026-12-16 下午 [🟢绿灯满血 · 集合刷题桥接补齐]`：用户反馈业务集合写通但刷题导向的容器用法仍偏虚，新增 `CollectionAlgoBridgeDrillTest.java`（含 `ArrayDeque`/`PriorityQueue` L1 示范 + 5 道 Hot 100 高频桥接题）作为优先强化关；同步完成 `00-INDEX-JavaSE.md` 索引更新并派发集合笔记建档指令，现同步进度交接至 Gemini 伴学。

---

## 5. 历史里程碑与已解决归档

- **2026-11-25（工程初始化 & 01–02 章过关）**：初始化 `010-SpringBoot` 多模块父工程（Spring Boot `4.1.3` / Spring `7.0.11` / JDK `21` / Tomcat `11.0.27` / JUnit `6.0.3`）；`demo1`、`demo2` 启动与 `mvn test` 全绿，实测 `GET /hello` 返回 200 并验证 Tomcat 11 中文 URL 编码规则。
- **2026-12-11（学习体系升级）**：落地 `95-学习指南` 三轨非线性路线、防打字机 20%/80% 记忆分层、三级盲区熔断协议，以及 `CLAUDE.md` / `PROGRESS.md` / `GEMINI-COACH.md` 三文件解耦闭环。
