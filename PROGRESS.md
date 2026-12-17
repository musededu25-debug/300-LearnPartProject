# PROGRESS · 全局冲刺实时热作战台（唯一进度、错题闪回与笔记反哺池）

> **设计原则（滑动窗口 · 永不膨胀）**：本文件是代码仓**唯一**的日常实时台账，只保留**当下活跃断点、未销号错题、待打补丁的笔记痛点**（各科完整章节目录归口 Obsidian `00-INDEX-<Topic>.md`，分科能力画像归口 `02-myself/07-SkillRadar.md`）。条目完成销号或反哺进笔记后**立即清理覆写**，严禁堆叠历史流水账！

---

## 1. 🔥 下次开机「2 分钟无脑点火步」与本周当前主线

- **当前冲刺坐标**：`W1 双线并行（12.18 下午 15:00 启动）—— ☀️ 下午（主攻）：JavaSE 集合收尾 + Stream 两段式完结 ｜ 🌙 晚上（切轨）：计算机网络第 3 站 传输层上篇破冰`
- **⚡ 12.18 下午 15:00 无脑点火步（先 Java 收官 → 再计网开新章）**：
  - **【时段一 · 下午 15:00–17:30｜JavaSE 集合 + Stream 完结（`fufu-springboot-demo3-se`）】**：
    1. **2 分钟热身 + 抽查 `#S02`**：打开 `CollectionAlgoBridgeDrillTest.java`（第 265 行），先口述 fail-fast 原理并手敲一行 `removeIf`，随后手敲完成第 5 关 `topKFrequentWords`（`HashMap` 计数 + `Integer.compare(c2, c1)` 降序 / `w1.compareTo(w2)` 升序 + `subList`），取消 `testLevel5` 注释跑绿 → **集合模块正式结课**。
    2. **Stream 两段式完结**：阶段 A 用极简列表敲熟剩余 4 个单点 API（`map`、`distinct`、JDK 21 `.toList()`、三参防重键 `toMap` & `groupingBy` / `::`）→ 阶段 B 补全 `chapter_stream/StreamL1GuidedTest.java` 跑绿 → **Stream 模块完结**，顺手采样反哺 `14` & `24` 两篇笔记。
  - **【时段二 · 晚上 19:00–21:30｜计网 Track A 第 3 站：传输层上篇（`21-UDP协议与TCP连接管理状态机.md`）】**：
    1. **2 分钟错题复检（`#C01/#C02`）**：跨对话抽查 DNS 全递归/多级迭代次数、指路包 Answer 区条数与访问网页总 RTT 构成。
    2. **传输层上篇破冰（~15% 卷面分，Track A 只看一至四节 + 第六节母题，跳过 Tomcat/SSH 生产节）**：教练先 5 分钟白话破冰（端口复用分用、UDP 反码检验和、TCP 序号与连接状态机）→ 倍速听 **第 25–26 讲（UDP）** + **第 30 讲（TCP 概述）**，精力充沛则顺势拿下 **第 34 讲（TCP 三次握手/四次挥手）**。
  - **【后续队列（12.19 起）】**：计网 `22` 传输层下篇（可靠传输与拥塞控制）→ `31 + 32` 网络层 → `41` 数据链路层 → `42` 物理层 → `98-习题精解`；Java 线进 `001-dataStructure` 秒杀 `LC0217` + `LC0001` → `demo1` 第 `03` 章 `@WebMvcTest` + `@MockitoBean` 切片测试。

---

## 2. 🎯 活跃错题与坏味道闪回池（连续 2 次不同对话抽查全对即销号删除）

| 编号 | 科目 | 暴露的卡点 / 坏味道 | 抽查考核方式（AI 只发中文意图/场景，严禁贴答案代码！） | 进度 |
| :---: | :---: | :--- | :--- | :---: |
| **#C01** | `[CN]` | ① 多级域名迭代次数（注：`www.cs.ustc.edu.cn` 5 次当堂复仇已对，待跨对话复检）；② 题干限定“所有服务器全程递归”时本地 DNS 只给根发 **1 条**（非多条） | 给出不同级数域名与递归/迭代限定词，口答本地 DNS 外发次数 | 🔴 `0/2` |
| **#C02** | `[CN]` | ① DNS 中间迭代指路回包里 **回答区 Answer 为 `0` 条**（`NS` 和胶水 `A` 装在权威区与附加区）；② 访问网页总耗时漏算建连后的 **HTTP 请求响应 `1 RTT`**（TCP 握手 `1 RTT` + 拿网页 `1 RTT` = `2 RTT`） | 口答迭代指路包 4 个区记录条数，及“DNS + TCP + HTTP”总 RTT 构成 | 🔴 `0/2` |
| **#S01** | `[SPRING]` | Boot 4 切片测试拆包（`spring-boot-starter-webmvc-test`）与 `@MockitoBean` 替换旧 `@MockBean` 尚未实机落位 | L1 带敲跑通后，次日抽查口述 `@WebMvcTest` 与 `@SpringBootTest` 区别及 Boot 4 注解变化 | 🔴 `0/2` |
| **#S02** | `[JAVASE]` | 增强 `for` 循环内直接调 `list.remove(x)` 抛 `ConcurrentModificationException` 原因不清，且未写出具体 `list.removeIf(...)` 代码（注：`record` 属性带 `()` 已于 12-17 答对销项） | 下午/晚上 Java 时段抽查：口述 fail-fast 检票员对账原理并手敲一行 `removeIf` 条件删除代码 | 🔴 `0/2` |

<details>
<summary>⏸️ W4 上云期再激活抽查的 Linux 终端薄弱点（点击展开，W1–W3 暂免抽查）</summary>

- **#W01 `[DEPLOY]`**：双引号 `"#!/usr/bin/env bash..."` 触发 `!` 历史展开报 `event not found`；混用 `>` 覆盖与 `>>` 追加（考单引号 `'...'` + `printf` 写测试脚本头，`0/2`）。
- **#W02 `[DEPLOY]`**：混淆第一行 Shebang（给内核指派解释器）与第二行 `set -Eeuo pipefail`（给 Bash 开遇错急刹）职责（考大白话口述，`0/2`）。
- **#W03 `[DEPLOY]`**：`mkdir -p`、`chmod +x`（曾误拼 `chomd`）、`file`、`timedatectl` 手生（考终端中文意图单命令盲敲，`0/2`）。
- **#W04 `[DEPLOY]`**：深层路径漏 `/` 变空格致 `touch` 参数切分；单行 `if` 误敲中文分号 `；`（考建测试文件前 `ls` 验路径，`0/2`）。
</details>

---

## 3. 📝 待反哺笔记问题池（微创补丁 + 状态流转 + 章末复习记录三同步 · 免架构讨论快车道）

> **记录与消费规则**：伴学过程中实时记入 **① 笔记跳跃点/所缺前置极简例子/实机新坑与专属白话理解；② 目标状态流转（刚开篇 → `学习中`；首轮学完跑通 → `待复习`；二刷/L4 口述过关 → `已掌握`）；③ 待追加进章末 `## 📝 复习记录` 的卡点摘要**。通过 `COACH.md` 场景 C（生成新窗口微创指令或本地 IDE 直改）落盘并过 `qa_obsidian.py --fix` 后立即清空对应行！

| 科目 | 目标 Obsidian 笔记文件（或索引） | 学习中暴露的真实痛点 / 待打补丁内容 | 状态 |
| :---: | :--- | :--- | :---: |
| `[JAVASE]` | `01-learn/01-Language/01-JavaSE/14-函数式编程Lambda与Optional.md` & `24-Stream流式处理与Collectors实战.md` | 结合 `Demo1.java` 与 12.18 下午 Stream 实操检验：① 笔记是否已有「极简 `List<String>` 单点 API 铺垫 → 业务对象链式流」平滑阶梯；② 是否醒目对比了黑马老写法（两参 `Collectors.toMap(k, v)` 遇重键炸 `IllegalStateException`、`.collect(Collectors.toList())`）与 JDK 21 现代防崩写法 | ⏳ 待 12.18 下午实操采样 |
