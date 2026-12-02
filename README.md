# mainagent

基于 Java 25、Spring Boot 4.2.0 和 Maven Wrapper，采用 xfg-ddd-skills 的七模块六边形架构。用 OpenIDEA 打开项目根目录。

| 模块 | 职责 |
| --- | --- |
| `mainagent-api` | 对外接口契约、请求和响应 DTO |
| `mainagent-trigger` | HTTP、事件和定时任务的入口，将请求交给用例 |
| `mainagent-case` | 按业务用例编排领域操作 |
| `mainagent-domain` | 聚合、实体、值对象、领域服务及仓储和外部端口接口 |
| `mainagent-infrastructure` | 实现领域定义的端口，处理 JDBC 持久化和外部系统调用 |
| `mainagent-types` | 跨模块共享的基础类型 |
| `mainagent-app` | Spring Boot 启动入口、模块装配、运行配置和集成测试 |

新增业务时，在 `domain` 下按业务边界建包。领域模块只依赖共享类型，基础设施依赖领域模块。应用入口为 `com.example.mainagent.MainagentApplication`。

## 构建与启动

在项目根目录打开 PowerShell，依次执行以下命令。

```powershell
.\mvnw.cmd clean verify
.\mvnw.cmd spring-boot:run
```

默认端口是 8080。也可以在根目录运行打包后的应用。

```powershell
java -jar .\mainagent-app\target\mainagent-app-0.0.1-SNAPSHOT.jar
```

## 本地 MySQL

本地配置使用根目录的 `.env`。新检出项目时，复制 `.env.example` 为 `.env` 并设置两个密码。使用 IDE 启动时，将工作目录设为项目根目录。

Docker 就绪后，在根目录启动 MySQL 并执行数据库读写测试。

```powershell
docker compose up -d --wait mysql
.\mvnw.cmd -pl mainagent-app -am "-Dtest=LocalDatabaseIT" "-Dsurefire.failIfNoSpecifiedTests=false" test
```

`LocalDatabaseIT` 通过应用数据源写入并读回临时表中的一条记录。常规构建运行 Spring 上下文测试，可以独立于 MySQL 完成。
