# 010-SpringBoot · Spring Boot 4 工程路由与版本约定

> **给 AI 的话（薄指针协议）**：本目录只做 **Spring Boot 4**（纯 Spring 7 / SSM 留在 `008-spring_springBoot_v2`）。不要扫描 `target/`、`.idea/` 或跨目录乱翻；本文件仅保留工程结构、版本硬断点与环境约定，**实时进度与伴学规则已解耦至下方两文件（绝不重复维护第二张进度表）**。

---

## 1. 三文件职责分工与知识库指针（SSOT）

| 角色 | 文件路径 | 唯一职责 |
| :--- | :--- | :--- |
| **工程路由（本文件）** | `303-Java/010-SpringBoot/CLAUDE.md` | Maven 多模块约定、Boot 2→4 硬断点对照、JDK 21 命令与安全护栏 |
| **进度与错题台账** | `303-Java/010-SpringBoot/PROGRESS.md` | 章节与子模块实时验收进度、下次开局断点、坏味道/错题销号台账（SSOT） |
| **伴学教练指令源** | `303-Java/010-SpringBoot/GEMINI-COACH.md` | 双 AI 伴学规约、需求驱动防打字机规则、CleanCode 审查红线与下课交接单 |
| **Obsidian 主题笔记** | `01-learn/02-Framework/03-SpringBoot/00-INDEX-SpringBoot.md` | 完整 `01–10` 章 + `95-学习指南` / `96-全景串联` / `97-练习路线` / `98-附录` / `99-速查表` |
| **编码规范红线** | `01-learn/04-CS/07-CleanCode/99-速查表-CleanCode.md` | 命名、卫语句、构造器注入、空安全、中文 Why 注释唯一真理源 |

- **关联上游笔记**：`01-learn/02-Framework/01-Spring/00-INDEX-Spring.md`、`02-SpringMVC/00-INDEX-SpringMVC.md`、`08-MyBatis/00-INDEX-MyBatis.md`、`05-Tools/05-JUnit/00-INDEX-JUnit.md`
- **关联下游笔记**：`01-learn/02-Framework/06-MyBatisPlus/00-INDEX-MyBatisPlus.md`、`03-Storage/02-Redis/00-INDEX-Redis.md`、`05-Tools/02-Linux/00-INDEX-Linux.md`
- **只读历史课程参考**：`/Users/m/Home/000-WorkHome/000-收集箱/新建文件夹/SSM资料/`（`04-springboot.rar`、`课程笔记.rar`，仅对照查阅，**一律按 Boot 4 改写**）。

---

## 2. 工程形态与子模块约定

```text
010-SpringBoot/
├── CLAUDE.md                        # 本文件（工程路由与版本硬断点）
├── PROGRESS.md                      # 实时进度、子模块验收与错题销号台账
├── GEMINI-COACH.md                  # 伴学教练唯一指令源
├── pom.xml                          # 聚合父工程（spring-boot-starter-parent:4.1.3）
├── fufu-springboot-demo1/           # 01/02/03 章：快速入门、配置对照与测试
├── fufu-springboot-demo2/           # 02/03 章：YAML + record 绑定与多环境
└── fufu-springboot-demo3-se/        # W1 JavaSE 工程强化沙盒：集合 / Lambda / Stream 场景演练（独立 POM 4.2.0）
```

- **Maven 子模块 vs 包分层**：按独立依赖组合新建 Maven 子模块（坐标 `com.fufu:fufu-springboot-<名>`，在父 `pom.xml` `<modules>` 登记）；同一应用内部按 `controller` / `service` / `mapper` / `pojo` / `config` / `exception` 分包，用到再建。
- **根包红线**：启动类必须位于最外层根包 `com.fufu.boot`，业务包一律为其子包，否则 `@ComponentScan` 扫不到。
- **凭据安全护栏**：远端 MySQL 8.4 经本机 **`127.0.0.1:3307`** 转发（不是 3306）；数据库、Redis、OSS 账号密码与 API Key 统一隔离在本地 `application-local.yml`（`.gitignore` 屏蔽），**严禁写入代码、文档或提交 Git**。
- **配置与编码约定**：配置文件统一用 `application.yml`；业务类统一 `private final` 构造器注入（字段注入仅限测试类）；遵循 `99-速查表-CleanCode.md`（卫语句、空安全、中文 Why 注释、零 `System.out.println`）。

---

## 3. 固定技术栈与 Boot 2 → Boot 4 硬断点速查

> **基线（实测有效）**：**Spring Boot 4.1.3** / **Spring Framework 7.0.11** / **JDK 21 LTS** / **Maven 3.10** / **Tomcat 11.0.27** / **JUnit 6.0.3** / **Jakarta EE 11** / **Jackson 3**。

| 项 | 课程旧写法（Boot 2 / 3） | 本工程现代写法（Boot 4.1.3） |
| :--- | :--- | :--- |
| Servlet / 注解包名 | `javax.servlet.*`、`javax.annotation.*` | **`jakarta.servlet.*`、`jakarta.annotation.*`** |
| JUnit 测试入口 | `@RunWith(SpringRunner.class)` + `org.junit.Test` | **删 `@RunWith`**，用 `@SpringBootTest` + **`org.junit.jupiter.api.Test`** |
| Mock 与切片测试 | `@MockBean` + 仅引 `spring-boot-starter-test` | **`@MockitoBean`**；`@WebMvcTest` 须额外引 **`spring-boot-starter-webmvc-test`**（支持 `RestTestClient`） |
| MySQL 驱动 | `mysql:mysql-connector-java:5.1.x` | **`com.mysql:mysql-connector-j`**（版本由 Boot 管理） |
| MyBatis / MP / Druid | 2.x / 3.x 旧 Starter | `mybatis-spring-boot-starter:4.1.0` / `mybatis-plus-spring-boot4-starter:3.5.18` / `druid-spring-boot-4-starter:1.2.28` |
| Redis 配置前缀 | `spring.redis.*` | **`spring.data.redis.*`** |
| 自动配置注册文件 | `META-INF/spring.factories` | **`META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports`** |
| 内嵌容器 | Tomcat / Jetty / Undertow | **Undertow 已官方移除**，默认 Tomcat 11（可选 Jetty 12） |

---

## 4. 常用命令与高频坑速查（在 `010-SpringBoot` 根目录执行）

```bash
# 编译并运行全部子模块测试（父 POM 固定 java.version=21；macOS 强制 JDK 21 可前缀 JAVA_HOME=/opt/homebrew/opt/openjdk@21）
mvn test

# 只测试 / 启动 / 打包指定子模块
mvn -pl fufu-springboot-demo1 test
mvn -pl fufu-springboot-demo1 spring-boot:run
mvn -pl fufu-springboot-demo1 clean package

# 验证 Tomcat 11 中文查询参数（直接传未编码中文会返回 400 Bad Request）
curl --get --data-urlencode "name=小明" http://localhost:8080/hello
```

| 高频报错现象 | 根因 | 快速处理 |
| :--- | :--- | :--- |
| `找不到 javax.*` / `@RunWith` / `@MockBean` | 照抄了旧课程 Boot 2/3 代码 | 改 `jakarta.*`、删 `@RunWith`、换 `@MockitoBean` |
| `@WebMvcTest` 编译找不到类 | Boot 4 将 Web MVC 切片测试从 `starter-test` 拆出 | 在子模块 `pom.xml` 补 `spring-boot-starter-webmvc-test`（`test` 作用域） |
| `Port 8080 was already in use` | 上一次运行进程未停 | macOS：`lsof -ti tcp:8080` 杀进程；或临时改 `--server.port=8081` |
| `No qualifying bean` / 接口 `404` | 缺 `@Service`/`@RestController` 或不在 `com.fufu.boot` 子包 | 补注解并将类移入启动类同级或子包 |
| `no main manifest attribute` | 子模块 `pom.xml` 漏了 `spring-boot-maven-plugin` | 补齐插件声明后重新 `mvn clean package` |
| `@ConfigurationProperties` 绑不上 | 缺 `@ConfigurationPropertiesScan` / `@EnableConfigurationProperties` 或字段不匹配 | 补扫描注解；确认 YAML `kebab-case` 与 Java `record` 字段驼峰一致 |
