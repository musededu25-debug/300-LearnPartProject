# PROGRESS · 全局冲刺实时热作战台（唯一进度、错题闪回与笔记反哺池）

> **设计原则（滑动窗口 · 永不膨胀）**：本文件是代码仓**唯一**的日常实时台账，只保留**当下活跃断点、未销号错题、待打补丁的笔记痛点**（各科完整章节目录归口 Obsidian `00-INDEX-<Topic>.md`，分科能力画像归口 `02-myself/07-SkillRadar.md`）。条目完成销号或反哺进笔记后**立即清理覆写**，严禁堆叠历史流水账！

---

## 1. 🔥 下次开机「2 分钟无脑点火步」与本周当前主线

- **当前冲刺坐标**：`W1（12.15–12.21）地基补齐与手感唤醒 · JavaSE 集合收尾 -> Stream 两段式破冰 -> Boot 03 切片测试 -> MySQL 进阶`
- **上次已完成快照**：集合进阶挑食视频 + `TechBrainCollectionPracticeTest`（3 关）+ `CollectionMuscleTrainingTest`（4 关）全绿；`CollectionAlgoBridgeDrillTest` 已敲通第 1~4 关（`HashSet` 交集、`HashMap` 单遍回看、`computeIfAbsent` 分组、`ArrayDeque` 括号栈，仅剩第 5 关）；黑马 Stream 视频已看完并在 `chapter_stream/Demo1.java` + `TestDemo.java` 亲手跑通 `.stream().filter().collect(Collectors.toList())` 与两参 `Collectors.toMap(k, v)`（基础破冰完成），Obsidian `14-函数式编程Lambda与Stream.md` 已就位。
- **⚡ 开机第 1 步（2 分钟见绿条点火）**：
  1. **收尾集合桥接第 5 关 + 1 分钟 `#S02` 闪回**：在 IDEA 打开 `303-Java/010-SpringBoot/fufu-springboot-demo3-se` 的 `chapter_collection/CollectionAlgoBridgeDrillTest.java`，教练先花 1 分钟白话讲透 `Comparator` 正负数规则，再手敲完成 `topKFrequentWords`（`HashMap` 计数 + `List.sort` 用 `Integer.compare` 防溢出 + `subList`）并取消 `testLevel5` 注释跑绿；口述复述 `#S02`（fail-fast 检票员机制 + `removeIf` / 正向装新集合）。
  2. **Stream 两段式进阶（承接昨晚 `Demo1.java` 破冰，严格阶段 A → 阶段 B）**：
     - **阶段 A（纯基本功补齐剩余单点）**：昨晚已敲通 `filter` / `Collectors.toList()` / 两参 `toMap`，先用极简 `List<Integer>` / `List<String>` 逐个敲熟尚未动手的 4 个单点 API：`map`、`distinct`、JDK 21 `.toList()`、三参防重键 `Collectors.toMap(k, v, (o, n) -> n)` 与 `Collectors.groupingBy`；
     - **阶段 B（复合业务场景关）**：再打开 `chapter_stream/StreamL1GuidedTest.java` 跑绿 3 个示范并补全 3 个业务 `// TODO`。
  3. **收官双杀（视当日红/黄/绿灯精力推进）**：
     - 去 `303-Java/007-CS/001-dataStructure` 拿热乎的 `HashSet`/`HashMap`/`ArrayDeque` 秒杀算法首胜 `LC0217`（存在重复元素）+ `LC0001`（两数之和）（余力可顺手收 `LC0049`/`LC0020`）；
     - 由教练给好完整 `import static` L1 骨架，25 分钟跑绿 `fufu-springboot-demo1` 的第 `03` 章 `@WebMvcTest` + `@MockitoBean` 切片测试（冲击 `#S01`），随后领 **MySQL 进阶（JOIN / 事务 / 索引）精选视频挑食单**。

---

## 2. 🎯 活跃错题与坏味道闪回池（连续 2 次不同对话抽查全对即销号删除）

| 编号 | 科目 | 暴露的卡点 / 坏味道 | 抽查考核方式（AI 只发中文意图/场景，严禁贴答案代码！） | 进度 |
| :---: | :---: | :--- | :--- | :---: |
| **#S01** | `[SPRING]` | Boot 4 切片测试拆包（`spring-boot-starter-webmvc-test`）与 `@MockitoBean` 替换旧 `@MockBean` 尚未实机落位 | L1 带敲跑通后，次日抽查口述 `@WebMvcTest` 与 `@SpringBootTest` 区别及 Boot 4 注解变化 | 🔴 `0/2` |
| **#S02** | `[JAVASE]` | ① 增强 `for` 循环内直接调 `linkedList.remove(s)` 抛 `ConcurrentModificationException`；② 访问 `record` 属性漏写 `()` | 给出列表条件过滤场景，要求口述 fail-fast 原因并写出 `removeIf` 或正向装新集合的安全写法 | 🔴 `0/2` |

<details>
<summary>⏸️ W4 上云期再激活抽查的 Linux 终端薄弱点（点击展开，W1–W3 暂免抽查）</summary>

- **#W01 `[DEPLOY]`**：双引号 `"#!/usr/bin/env bash..."` 触发 `!` 历史展开报 `event not found`；混用 `>` 覆盖与 `>>` 追加（考单引号 `'...'` + `printf` 写测试脚本头，`0/2`）。
- **#W02 `[DEPLOY]`**：混淆第一行 Shebang（给内核指派解释器）与第二行 `set -Eeuo pipefail`（给 Bash 开遇错急刹）职责（考大白话口述，`0/2`）。
- **#W03 `[DEPLOY]`**：`mkdir -p`、`chmod +x`（曾误拼 `chomd`）、`file`、`timedatectl` 手生（考终端中文意图单命令盲敲，`0/2`）。
- **#W04 `[DEPLOY]`**：深层路径漏 `/` 变空格致 `touch` 参数切分；单行 `if` 误敲中文分号 `；`（考建测试文件前 `ls` 验路径，`0/2`）。
</details>

---

## 3. 📝 待反哺笔记问题池（Note Patch Queue · 攒够一波说「生成笔记修改指令」一键打补丁）

> **记录规则**：伴学过程中凡发现 **① 笔记某段跨度太大/看不懂；② 缺前置极简单点小例子；③ 你实机踩出的新报错与神仙大白话理解；④ 已学完待批量更新 `status` 的章节**，由伴学 AI 实时记入下表（不打断当前敲代码心流）。生成新窗口修改指令并落盘后，立即清空对应行！

| 科目 | 目标 Obsidian 笔记文件（或索引） | 学习中暴露的真实痛点 / 待打补丁内容 | 状态 |
| :---: | :--- | :--- | :---: |
| `[JAVASE]` | `01-learn/01-Language/01-JavaSE/14-函数式编程Lambda与Stream.md` | 结合昨晚 `Demo1.java` 实操与明日练习检验：① 笔记是否已有「极简 `List<String>` 单点 API 铺垫 → 业务对象链式流」平滑阶梯；② 是否醒目对比了黑马老写法（两参 `Collectors.toMap(k, v)` 遇重键炸 `IllegalStateException`、`.collect(Collectors.toList())`）与 JDK 21 现代防崩写法 | ⏳ 待明日实操采样 |
