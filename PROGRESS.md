# PROGRESS · 全局冲刺实时热作战台（唯一进度、错题闪回与笔记反哺池）

> **设计原则（滑动窗口 · 永不膨胀）**：本文件是代码仓**唯一**的日常实时台账，只保留**当下活跃断点、未销号错题、待打补丁的笔记痛点**（各科完整章节目录归口 Obsidian `00-INDEX-<Topic>.md`，分科能力画像归口 `02-myself/07-SkillRadar.md`）。条目完成销号或反哺进笔记后**立即清理覆写**，严禁堆叠历史流水账！

---

## 1. 🔥 下次开机「2 分钟无脑点火步」与期末双线精准作战表

- **当前冲刺坐标**：`12.21(周一)–12.25(周五) 期末决战周 —— 🎯 80% 精力决战计网 Track A（周五考，周四顺带过移动应用）｜ ⚡ 20% 精力（每天仅 40min 换脑）无痛收尾 JavaSE 实操并保 GitHub 绿墙（MySQL 进阶战略锁定 12.25 周五下午考完计网立刻开火！）`
- **⚡ 12.22（周二 · 🟢满血 6h）开机「2 分钟无脑点火步」（反完美主义铁律：60 分够用即走，绝不逐字重啃长笔记！）**：
  1. **【上午 2.5h · 完结 `21` 章 TCP 首部与连接状态机】**：
     - 2 分钟复检 `#C01/#C02` 错题；
     - 教练 3 分钟串通 `21` 章第 3 节（TCP 20B 首部/字节流序号）→ 倍速看 **第 30 讲** → 练 1 道序号微题；
     - 教练串通 `21` 章第 4 节（三次握手/四次挥手/`TIME_WAIT 2MSL`）→ 倍速看 **第 34 讲** → 手算 `21` 章必做母题（跳过第 5 节 Tomcat，**`21` 章正式通关**）。
  2. **【下午 2.5h · 一口气打通 `22` 章可靠传输 + 流量/拥塞控制（卷面头号大题区）】**：
     - 倍速看 **第 27–29 讲**（吃透停止等待 / GBN / SR 窗口上限与累计/选择确认）；
     - 倍速看 **第 31–33 讲**（吃透 `rwnd` 流量控制 + `cwnd` 慢启动/拥塞避免/快重传折线与 `min(cwnd, rwnd)`）；
     - 闭卷手算第 `35` 讲后半例题与 `22` 章必做母题（**传输层 ~35% 分值全拿稳**）。
  3. **【晚上 1h · JavaSE 换脑保温 35min + 网络层破冰 25min】**：
     - JavaSE：5 分钟填完 `Chapter14FunctionalAndMethodRefDrillTest.java` 的 `drill2` 跑绿 → 30 分钟 L1 带敲 `14` 章 `Optional` 防空链（`ofNullable`/`map`/`orElseGet`）续绿墙；
     - 计网预热：由教练 5 分钟破冰 `31` 章 IPv4 首部与 CIDR 掩码直觉，为周三全速推进网络层铺路。
- **📅 12.22–01.01 硬死线排期锁死（消除两头焦虑）**：
  - **`12.22 周二`**：计网 `31 + 32` 网络层全拿下（CIDR/IP 分片 `8B` 偏移/Dijkstra/DV 手算，~30% 分值） + Java 35min 收尾 `21` 章 `removeIf/sort` 与集合第 5 关；
  - **`12.23 周三`**：白天计网 `41` 数据链路层（CRC/CSMA-CD/ARP/交换机）+ `42` 物理层（香农 dB/曼彻斯特/CDMA） + Java 40min 跑绿 `24` 章 Stream 核心 4 连招（**JavaSE 正式结课**）；**周三晚 + 周四上午留半天看《移动应用》**；
  - **`12.24 周四`**：考完移动应用 → 下午+晚上用 `98-习题精解` & `99-速查表` 闭卷总检**计网 10 大定量计算母题** + Java 15min 刷 `LC0217` 续绿墙 → **`12.25 周五` 高分拿下计网**；
  - **`12.25 周五下午 ～ 01.01（OS 考前）`**：**主攻 MySQL 进阶（每天 4.5h）** + **副线每天 1.5h 直接刷 OS 计算/同步母题查漏补缺**；**`01.02` 起进入连续 45 天无课全职冲刺 `TechBrain` + Hot 100**，稳保 2 月中旬春节返工第一波投递！

---

## 2. 🎯 活跃错题与坏味道闪回池（连续 2 次不同对话抽查全对即销号删除）

| 编号 | 科目 | 暴露的卡点 / 坏味道 | 抽查考核方式（AI 只发中文意图/场景，严禁贴答案代码！） | 进度 |
| :---: | :---: | :--- | :--- | :---: |
| **#C01** | `[CN]` | 多级域名迭代次数多算 1 次（`mail.ai.tsinghua.edu.cn` 5 段域名误答 6 次：最左段是主机名非服务器，**最多外发次数 = `.` 分隔总段数**；注：全递归发 `1` 条已答对） | 给出不同级数域名与递归/迭代限定词，口答本地 DNS 外发次数 | 🟡 `1/2` |
| **#C02** | `[CN]` | ① 迭代指路包 4 区名与 Answer=`0`/权威=`NS` 已对，但**附加区具体放“胶水 `A` 记录（下级 NS 的 IP）”**仍模糊；② 算总 RTT 时漏乘迭代次数（4 次迭代应为 `4 RTT`），且拿到 IP 后**再次漏掉 TCP 三次握手建连 `1 RTT`**（网页段应为 TCP 握手 `1 RTT` + HTTP 请求响应 `1 RTT` = `2 RTT`） | 口答迭代指路包附加区记录类型，及“N 次 DNS 迭代 + TCP 握手 + HTTP”总 RTT 构成 | 🔴 `0/2` |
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
| `[CN]` | `01-learn/04-CS/08-ComputerNetworks/21-UDP协议与TCP连接管理状态机.md` | ① 第 1–2 节已落盘（`status: 学习中`）；② **第 3 节 `20B` 首部全套反哺（必补下方暂存的 2 张 SVG 源码 + 单包套表实例 + 5 大追问破障桥 + 二进制秒算尺）**：a) 嵌入**图 1「5 层抽屉柜（`5 × 4B = 20B`）首部比例 SVG」** + 单包 5 层具象填表实例；b) 嵌入**图 2「数据偏移一刀切开变长面单与业务正文 SVG」**，破除“数据偏移=拆包拼包序号”误区（跨包拼装靠 `seq`，勿混明日 IP 片偏移；因扩展层 `0~40B` 变长，数据偏移 `5~15` 层 `×4B = 20B~60B` 指示内核跳过前多少字节切出正文，扩展字节 `= (层数-5)×4B`）；c) **`ack` 非一发一回**：流水线连发 + 累计确认（缺口处死咬催件）+ 全双工顺风车捎带回执；d) **6 大开关=快递属性勾选框**（重点区分第 4 层大写 `ACK` `1bit` 开关 vs 第 3 层小写 `ack` `4B` 数字框，及 `SYN`/`FIN`/`RST`/`PSH`/`URG` 场景）；e) **接收缓存 vs `rwnd`**=内核替忙碌应用暂存数据的菜鸟驿站货架 + 门口剩余空位告示牌；f) **扩展层 `0~40B`**=按需选配临时便利贴（仅握手贴 `MSS`、仅丢包贴 `SACK`）；g) 补入 **`128·64·32·16｜8·4·2·1` 计网进制秒算尺折叠块/精读提示**（二进制→十进制亮 `1` 相加与连续全 `1` 左邻减 `1` 口诀、4 位一组 `8421` 转十六进制、3 位一组 `421` 转八进制区分） | 🔄 学习中 |
| `[JAVASE]` | `01-learn/01-Language/01-JavaSE/00-INDEX-JavaSE.md`（预留 `03` 与 `41` 章建档需求） | 用户定制建档备忘（**保留勿删**，开新窗走 `06-NOTE-DISPATCH.md` 时消费）：① `41-现代Java语言特性演进.md`（或独立拆出 `record` 专章）必须以「传统 `class` POJO vs Lombok `@Data` vs `record`」1:1 对照起步，讲透全参头、紧凑构造器、内嵌 `static` 工厂写法及 Entity vs DTO 选型；② `03-常用核心类` 必收 `java.util.Objects`（`requireNonNull`/`equals`/`nonNull`）判空选型指南 | 📌 长期备忘（保留） |
| `[JAVASE]` | `01-learn/01-Language/01-JavaSE/24-Stream流式处理与Collectors实战.md` | 结合 `Demo1.java` 与后续 Stream 实操检验（**保留勿删**）：① 单点极简 `List<String>` 算子铺垫 → 业务对象链式流；② 黑马老写法（两参 `toMap` 遇重键炸异常、`Collectors.toList()`）vs JDK 21 `.toList()` 与三参防崩 `toMap` 对照 | ⏳ 待回桌实操采样（保留） |

<details>
<summary>📎 待落盘 `21` 章第 3 节两张 SVG 源码暂存（供新窗口/本地微创直取，落盘笔记后随同上表条目一并清空）</summary>

#### 图 1：TCP 20B 固定首部「5 层抽屉柜（每层 32 bit = 4B）」比例 SVG

```html
<svg viewBox="0 0 680 336" xmlns="http://www.w3.org/2000/svg">
<style>
text{font-family:'Google Sans Flex',var(--font-family,'Google Sans',sans-serif);font-weight:400;stroke:none}
.h-lbl{font-size:15px;fill:var(--text-primary,#000000);fill:light-dark(#000000,#e6e6e6)}
.h-sub{font-size:13px;fill:var(--text-secondary,#6b6b6b);fill:light-dark(#6b6b6b,#969696)}
.h-code{font-family:'Google Sans Code',ui-monospace,monospace;font-size:13px;font-style:italic;fill:var(--text-primary,#000000);fill:light-dark(#000000,#e6e6e6)}
.h-box{fill:var(--bg-card,#eceae6);fill:light-dark(#eceae6,#24262b);stroke:#4a5058;stroke:light-dark(#4a5058,#b8bcc2);stroke-width:1.1}
.h-alt{fill:var(--bg,#f6f5f2);fill:light-dark(#f6f5f2,#1b1d21)}
.h-foc{fill:var(--accent-container,#dcf1ff);fill:light-dark(#dcf1ff,#1b2e47)}
.h-foci{fill:#c5e6ff;fill:light-dark(#c5e6ff,#233d5e)}
.h-opt{fill:var(--grid,#e4e2dd);fill:light-dark(#e4e2dd,#16181c);stroke:#888c92;stroke:light-dark(#888c92,#70757d);stroke-width:0.9}
.h-sep{fill:none;stroke:#888c92;stroke:light-dark(#888c92,#70757d);stroke-width:0.9}
.h-fsep{fill:none;stroke:var(--accent,#3186ff);stroke:light-dark(#3186ff,#9dd2ff);stroke-width:1.1}
</style>
<defs>
<clipPath id="tcp-cab"><rect x="84" y="38" width="576" height="240" rx="14" fill="#000000"/></clipPath>
</defs>
<text class="h-sub" x="84" y="24" dominant-baseline="central">0 bit</text>
<text class="h-sub" x="156" y="24" text-anchor="middle" dominant-baseline="central">4</text>
<text class="h-sub" x="264" y="24" text-anchor="middle" dominant-baseline="central">10</text>
<text class="h-sub" x="372" y="24" text-anchor="middle" dominant-baseline="central">16 bit (2B 中线)</text>
<text class="h-sub" x="660" y="24" text-anchor="end" dominant-baseline="central">31 bit (每层 4B)</text>
<g clip-path="url(#tcp-cab)">
<rect class="h-alt" x="84" y="38" width="576" height="48"/>
<rect class="h-box" x="84" y="86" width="576" height="48" stroke="none"/>
<rect class="h-alt" x="84" y="134" width="576" height="48"/>
<rect class="h-foc" x="84" y="182" width="576" height="48"/>
<rect class="h-foci" x="84" y="182" width="72" height="48"/>
<rect class="h-foci" x="264" y="182" width="108" height="48"/>
<rect class="h-box" x="84" y="230" width="576" height="48" stroke="none"/>
<line class="h-sep" x1="372" y1="38" x2="372" y2="86"/>
<line class="h-sep" x1="84" y1="86" x2="660" y2="86"/>
<line class="h-sep" x1="84" y1="134" x2="660" y2="134"/>
<line class="h-fsep" x1="84" y1="182" x2="660" y2="182"/>
<line class="h-fsep" x1="156" y1="182" x2="156" y2="230"/>
<line class="h-fsep" x1="264" y1="182" x2="264" y2="230"/>
<line class="h-fsep" x1="372" y1="182" x2="372" y2="230"/>
<line class="h-fsep" x1="84" y1="230" x2="660" y2="230"/>
<line class="h-sep" x1="372" y1="230" x2="372" y2="278"/>
</g>
<rect x="84" y="38" width="576" height="240" rx="14" fill="none" stroke="#4a5058" style="stroke:light-dark(#4a5058,#b8bcc2);stroke-width:1.15"/>
<rect class="h-opt" x="84" y="286" width="576" height="36" rx="10"/>
<text class="h-sub" x="74" y="62" text-anchor="end" dominant-baseline="central">1层 4B</text>
<text class="h-sub" x="74" y="110" text-anchor="end" dominant-baseline="central">2层 4B</text>
<text class="h-sub" x="74" y="158" text-anchor="end" dominant-baseline="central">3层 4B</text>
<text class="h-sub" x="74" y="206" text-anchor="end" dominant-baseline="central">4层 4B</text>
<text class="h-sub" x="74" y="254" text-anchor="end" dominant-baseline="central">5层 4B</text>
<text class="h-sub" x="74" y="304" text-anchor="end" dominant-baseline="central">扩展层</text>
<text class="h-lbl" x="228" y="54" text-anchor="middle" dominant-baseline="central">源端口号 (2B)</text>
<text class="h-sub" x="228" y="72" text-anchor="middle" dominant-baseline="central">寄件进程门牌 (16 bit)</text>
<text class="h-lbl" x="516" y="54" text-anchor="middle" dominant-baseline="central">目的端口号 (2B)</text>
<text class="h-sub" x="516" y="72" text-anchor="middle" dominant-baseline="central">收件进程门牌 (16 bit)</text>
<text class="h-lbl" x="372" y="102" text-anchor="middle" dominant-baseline="central">序号 seq (4B / 32 bit)</text>
<text class="h-sub" x="372" y="120" text-anchor="middle" dominant-baseline="central">本段携带的第 1 个数据字节编号</text>
<text class="h-lbl" x="372" y="150" text-anchor="middle" dominant-baseline="central">确认号 ack (4B / 32 bit)</text>
<text class="h-sub" x="372" y="168" text-anchor="middle" dominant-baseline="central">捎带催件回执：期望收到对方的下一字节编号</text>
<text class="h-sub" x="120" y="198" text-anchor="middle" dominant-baseline="central">数据偏移</text>
<text class="h-code" x="120" y="216" text-anchor="middle" dominant-baseline="central">4bit</text>
<text class="h-sub" x="210" y="198" text-anchor="middle" dominant-baseline="central">保留</text>
<text class="h-sub" x="210" y="216" text-anchor="middle" dominant-baseline="central">6bit 全0</text>
<text class="h-sub" x="318" y="198" text-anchor="middle" dominant-baseline="central">6 大开关</text>
<text class="h-code" x="318" y="216" text-anchor="middle" dominant-baseline="central">U A P R S F</text>
<text class="h-lbl" x="516" y="198" text-anchor="middle" dominant-baseline="central">接收窗口 rwnd (2B)</text>
<text class="h-sub" x="516" y="216" text-anchor="middle" dominant-baseline="central">我方接收缓存还剩多少空位</text>
<text class="h-lbl" x="228" y="246" text-anchor="middle" dominant-baseline="central">检验和 (2B)</text>
<text class="h-sub" x="228" y="264" text-anchor="middle" dominant-baseline="central">拼 12B 伪首部反码求和</text>
<text class="h-lbl" x="516" y="246" text-anchor="middle" dominant-baseline="central">紧急指针 (2B)</text>
<text class="h-sub" x="516" y="264" text-anchor="middle" dominant-baseline="central">仅 URG=1 时有效</text>
<text class="h-sub" x="372" y="304" text-anchor="middle" dominant-baseline="central">可选扩展选项 (0 ~ 40B，按 4B 整层对齐 → 首部总长 5 ~ 15 层 = 20B ~ 60B)</text>
</svg>
```

#### 图 2：数据偏移「一刀切开变长面单与业务正文」示意图 SVG

```html
<svg viewBox="0 0 680 180" xmlns="http://www.w3.org/2000/svg">
<style>
text{font-family:'Google Sans Flex',var(--font-family,'Google Sans',sans-serif);font-weight:400;stroke:none}
.c-lbl{font-size:15px;fill:var(--text-primary,#000000);fill:light-dark(#000000,#e6e6e6)}
.c-sub{font-size:13px;fill:var(--text-secondary,#6b6b6b);fill:light-dark(#6b6b6b,#969696)}
.c-fix{fill:var(--bg-card,#eceae6);fill:light-dark(#eceae6,#24262b)}
.c-ext{fill:var(--accent-container,#dcf1ff);fill:light-dark(#dcf1ff,#1b2e47)}
.c-pay{fill:var(--bg,#f6f5f2);fill:light-dark(#f6f5f2,#191b1f)}
.c-out{fill:none;stroke:#4a5058;stroke:light-dark(#4a5058,#b8bcc2);stroke-width:1.1}
.c-sep{fill:none;stroke:#888c92;stroke:light-dark(#888c92,#70757d);stroke-width:0.9}
.c-cut{fill:none;stroke:var(--accent,#3186ff);stroke:light-dark(#3186ff,#9dd2ff);stroke-width:1.8;stroke-linecap:round}
.c-dim{fill:none;stroke:var(--accent,#3186ff);stroke:light-dark(#3186ff,#9dd2ff);stroke-width:1.1}
</style>
<defs>
<clipPath id="pkt-cl"><rect x="32" y="62" width="616" height="54" rx="12" fill="#000000"/></clipPath>
</defs>
<text class="c-sub" x="190" y="20" text-anchor="middle" dominant-baseline="central">数据偏移 = 7 层 (7 × 4B = 28B 面单总厚度)</text>
<path class="c-dim" d="M32 48V38H348V48"/>
<g clip-path="url(#pkt-cl)">
<rect class="c-fix" x="32" y="62" width="208" height="54"/>
<rect class="c-ext" x="240" y="62" width="108" height="54"/>
<rect class="c-pay" x="348" y="62" width="300" height="54"/>
<line class="c-sep" x1="240" y1="62" x2="240" y2="116"/>
</g>
<rect class="c-out" x="32" y="62" width="616" height="54" rx="12"/>
<line class="c-cut" x1="348" y1="48" x2="348" y2="132"/>
<text class="c-lbl" x="136" y="81" text-anchor="middle" dominant-baseline="central">固定首部 20B</text>
<text class="c-sub" x="136" y="99" text-anchor="middle" dominant-baseline="central">固定 5 层</text>
<text class="c-lbl" x="294" y="81" text-anchor="middle" dominant-baseline="central">扩展层 8B</text>
<text class="c-sub" x="294" y="99" text-anchor="middle" dominant-baseline="central">选配 2 层</text>
<text class="c-lbl" x="498" y="81" text-anchor="middle" dominant-baseline="central">应用层业务数据</text>
<text class="c-sub" x="498" y="99" text-anchor="middle" dominant-baseline="central">交给 Java 程序的真实货物 (靠 seq 跨包拼装)</text>
<text class="c-sub" x="348" y="154" text-anchor="middle" dominant-baseline="central">内核按「数据偏移」在此一刀切开：左边撕掉面单，从第 29 字节起才是业务正文</text>
</svg>
```
</details>
