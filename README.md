# mini-mall

基于 Spring Boot 的 Maven 多模块商城后端，提供用户认证、订单、账单和物流轨迹相关 REST API。

## 简介

项目以 `mall-app` 作为可运行入口，并按用户、订单、账单、物流及公共能力拆分模块。用户可注册、登录并刷新 JWT；认证后的请求可管理本人订单和账单，以及物流单与物流轨迹。数据使用 MySQL 持久化，应用启动时由 Flyway 执行表结构迁移。

## 技术栈

| 类别 | 实际使用 |
| --- | --- |
| Java | 21 |
| Spring Boot | 3.5.5 |
| Web 与参数校验 | Spring Web、Spring Validation |
| 数据库 | MySQL、JDBC、MySQL Connector/J |
| ORM | MyBatis-Plus 3.5.12（含分页插件） |
| 数据库迁移 | Flyway Core、Flyway MySQL；Maven 插件 11.7.2 |
| 安全认证 | Spring Security、BCrypt、JWT（JJWT 0.13.0） |
| Redis | Spring Data Redis；默认配置了 Redis 连接 |
| 其他 | Lombok |

项目未配置 Swagger、Springdoc 或 Knife4j。

## 项目结构

```text
.
├── pom.xml                         # 聚合父 POM，声明模块与版本
├── mall-app/
│   └── src/main/
│       ├── java/com/zhyp/mall/      # Spring Boot 启动类
│       └── resources/application.yml # 数据源、Redis、Flyway、JWT 配置
├── mall-common/
│   └── src/main/
│       ├── java/com/zhyp/mall/common/ # 安全、统一响应、异常、MyBatis-Plus 配置
│       └── resources/db/migration/  # Flyway 建表脚本
├── mall-user/                       # 用户注册、登录与当前用户信息
├── mall-order/                      # 订单创建、查询、分页与状态更新
├── mall-bill/                       # 账单创建、查询与状态更新
├── mall-shipment/                   # 物流单及物流轨迹管理
└── mini-mall.postman_collection.json # Postman 接口集合
```

各业务模块的主要代码位于 `src/main/java` 下的 `controller`、`service`、`mapper`、`entity` 与 `dto` 包中。当前未发现 `src/test` 测试源目录。

## 核心功能

- 用户注册：校验手机号和密码长度，以 BCrypt 加密密码后写入 `sys_user`。
- 登录与令牌刷新：使用手机号和密码登录，返回 access token 与 refresh token。
- 当前用户信息：通过 Bearer JWT 识别当前用户并查询个人信息。
- 订单：创建、查看本人订单、分页列出本人订单，以及更新订单状态。
- 账单：为订单创建账单、查询本人账单、更新账单状态；同一订单只能创建一条账单。
- 物流：创建物流单、按订单查询物流、更新物流状态，并维护物流轨迹。
- 统一返回与异常处理：Controller 返回值统一包装为 `code`、`message`、`data` 结构。

## 核心流程

```mermaid
flowchart LR
    Client[客户端] --> Filter[JWT 认证过滤器]
    Filter --> Controller[业务 Controller]
    Controller --> Service[业务 Service]
    Service --> Mapper[MyBatis-Plus Mapper]
    Mapper --> MySQL[(MySQL)]
    App[MallApplication 启动] --> Flyway[Flyway 迁移]
    Flyway --> MySQL
```

`POST /api/users`、`POST /api/auth/login` 和 `POST /api/auth/refresh` 无需认证；其余接口需要请求头 `Authorization: Bearer <access-token>`。

## API

所有接口默认监听 `http://localhost:8080`，响应体由统一响应处理器包装。以下为主要接口：

| 方法 | 路径 | 说明 |
| --- | --- | --- |
| POST | `/api/users` | 注册用户 |
| POST | `/api/auth/login` | 使用手机号和密码登录，获取 token |
| POST | `/api/auth/refresh` | 使用 refresh token 换取新 token |
| GET | `/api/users/me` | 获取当前登录用户信息 |
| POST | `/api/orders` | 创建当前用户的订单 |
| GET | `/api/orders?current=1&size=10` | 分页查询当前用户订单（`size` 最大为 100） |
| GET | `/api/orders/{id}` | 查询当前用户的指定订单 |
| PATCH | `/api/orders/{id}/status` | 更新当前用户订单状态 |
| POST | `/api/bills` | 创建当前用户账单 |
| GET | `/api/bills` | 查询当前用户账单列表 |
| PATCH | `/api/bills/{id}/status` | 更新当前用户账单状态 |
| POST | `/api/shipments` | 创建物流单 |
| GET | `/api/shipments/order/{orderId}` | 按订单查询物流单 |
| PATCH | `/api/shipments/{id}/status` | 更新物流状态 |
| POST | `/api/shipments/{shipmentId}/tracking` | 新增物流轨迹 |
| GET | `/api/shipments/{shipmentId}/tracking` | 查询物流轨迹 |

可导入仓库根目录的 `mini-mall.postman_collection.json` 调用完整接口集合。集合默认以 `http://localhost:8080` 为服务地址，登录成功后会保存 token 变量。

## 配置

运行配置位于 `mall-app/src/main/resources/application.yml`。本地启动前请按实际环境调整下列配置，切勿将真实凭据提交到仓库：

| 配置项 | 用途 |
| --- | --- |
| `spring.datasource.url` | MySQL 连接地址；默认数据库名为 `mini_mall` |
| `spring.datasource.username` | MySQL 用户名，使用 `<your-value>` |
| `spring.datasource.password` | MySQL 密码，使用 `<your-value>` |
| `spring.data.redis.host` / `port` / `database` | Redis 连接配置，默认指向本机 6379 端口、数据库 0 |
| `server.port` | HTTP 服务端口，默认 `8080` |
| `jwt.secret` | JWT 签名密钥；可通过环境变量 `JWT_SECRET` 覆盖，应设置为足够长的随机值 |
| `spring.flyway.*` | 启动时执行 `classpath:db/migration` 中的 MySQL 建表迁移 |

MySQL 是必需依赖：请先创建 `mini_mall` 数据库，并确保配置用户具备该库的建表权限；Flyway 会创建 `sys_user`、`sys_order`、`sys_bill`、`sys_shipment` 和 `sys_shipment_tracking` 表。项目包含 Redis 依赖及连接配置，但当前业务源码未调用 Redis 操作。

## 本地运行

前置条件：JDK 21、Maven、可访问的 MySQL。项目未提供 Maven Wrapper，也未在 POM 中声明 `spring-boot-maven-plugin`；因此当前仓库不能直接使用 `mvn spring-boot:run` 或生成可执行 Boot Jar。

1. 创建数据库并完成 `mall-app/src/main/resources/application.yml` 中的数据源配置；建议通过环境变量设置 JWT 密钥：

   ```bash
   export JWT_SECRET='<your-value>'
   ```

2. 在仓库根目录编译全部模块：

   ```bash
   mvn -pl mall-app -am package
   ```

   编译成功后，需要在 IDE 中以 `com.zhyp.mall.MallApplication` 作为主类运行 `mall-app`；应用会在启动时执行 Flyway 迁移，并监听 `http://localhost:8080`。先调用注册、登录接口，再携带 access token 调用受保护接口。

## 测试

当前仓库没有 `src/test` 测试源文件。`mall-user` 和 `mall-common` 虽声明了 `spring-boot-starter-test` 依赖，但尚未提供测试用例。

## 注意事项

- 订单状态取值为 `0` 至 `6`；账单状态取值为 `0` 至 `3`；物流单状态取值为 `0` 至 `5`；物流轨迹状态取值为 `1` 至 `6`。
- 订单和账单查询、状态更新按当前 JWT 中的用户 ID 限制；物流模块只要求登录，服务实现未按用户或订单归属做额外校验。
- 请替换配置文件中已有的数据库密码和 JWT 开发默认值，尤其不要在生产环境使用默认 JWT 密钥。
- 当前 Maven 构建还要求 JDK 21；使用低于 21 的 JDK 会出现“无效的目标发行版：21”。
- 如需命令行直接运行，需先在 `mall-app/pom.xml` 增加 Spring Boot Maven Plugin 或配置可执行 Boot Jar；这属于项目构建配置调整，本文档未修改 POM。
