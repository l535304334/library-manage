# 图书管理系统（Library Manage）

一个基于 Spring Boot + MyBatis + Vue 3 的图书管理示例项目，演示单表 CRUD、多条件动态查询、参数校验与前后端分离开发。

## 项目背景

本项目是课程实践中的图书管理示例，用于练习 Spring Boot + MyBatis 的单表 CRUD、动态条件查询、服务端参数校验，以及 Vue 3 前端与后端接口的联调。项目规模较小，定位为课程展示与本地演示，不是生产级图书管理系统。

## 主要设计取舍

- **单表模型**：仅保留 `book` 一张表，聚焦 CRUD 与查询示例，不引入借阅、库存、用户等复杂领域模型。
- **无鉴权**：后端未引入 Spring Security，接口默认开放，仅适合本地隔离环境；公网部署前必须自行补充认证与授权。
- **建表脚本由实体与 Mapper 反推**：`src/main/resources/schema.sql` 已在隔离 MySQL 8.0.42 上验证，未在原开发库执行。
- **双前端示例**：同时保留 `static/user.html` 单页示例与 `library-manage-frontend/` Vue 工程，便于对比不同前端组织方式。

## 技术栈

| 层级 | 技术与版本 |
|---|---|
| 后端 | Java 17、Spring Boot 3.3.0、MyBatis Spring Boot Starter 3.0.4、Lombok、MySQL 8 |
| 前端 | Vue 3.5、Vue Router 4.5、Element Plus 2.9、Axios、Vite 6.x |
| 页面 | `src/main/resources/static/user.html`（内嵌 Vue 3 + Axios 的单页示例） |
| 测试 | Spring Boot Test（上下文加载） |

## 功能

- 图书新增、修改、删除、列表查询
- 按书名 / 作者 / 出版社 / 最低价格组合查询
- 服务端参数校验（书名、作者、出版社非空，价格非负）
- `GET /page/table` 返回服务端渲染的图书表格页
- `GET /user.html` 提供基于本地 Vue/Axios 的前端示例页

## 系统架构

```text
Vue 3 + Element Plus (Vite, :5173) ──/book 代理──▶ Spring Boot (:8080)
                                                       │
                                    BookController / BookPageController
                                                       │
                                                BookService
                                                       │
                                          BookMapper (XML, MyBatis)
                                                       │
                                              MySQL 8 `library`
```

- 后端同时提供 REST 接口（`/book/**`）、服务端表格页（`/page/table`）和静态示例页（`/user.html`）。
- 前端开发期通过 Vite 将 `/book` 代理到 `8080`；后端未引入 Spring Security，无鉴权。
- 项目为单表 CRUD 示例，`book` 表结构与 `Book` 实体、`BookMapper.xml` 一一对应。

## 目录结构

```text
src/main/java/com/ncu/library/
  common/      # 统一响应、CORS、全局异常
  controller/  # BookController（REST）与 BookPageController（表格页）
  mapper/      # BookMapper
  pojo/        # Book 实体
  service/     # 业务接口与实现
src/main/resources/
  mapper/BookMapper.xml
  static/user.html
  static/js/axios.min.js
  static/js/vue.esm-browser.js
  application-example.yml
library-manage-frontend/  # Vue 3 + Element Plus 前端
```

## 数据库准备

项目提供参考建表脚本 [src/main/resources/schema.sql](src/main/resources/schema.sql)（根据 Book 实体与 Mapper 整理，2026-12-09 已在隔离 MySQL 8.0.42 上执行验证，未在原开发库执行）：

```bash
mysql -u root -p < src/main/resources/schema.sql
```

脚本会创建 `library` 数据库与 `book` 表。字段与实体、Mapper 对应如下：

| 列名 | 类型建议 | 说明 |
|---|---|---|
| `book_id` | INT，主键自增 | 图书号 |
| `book_name` | VARCHAR | 图书名，非空 |
| `author` | VARCHAR | 作者，非空 |
| `price` | DECIMAL(10,2) | 价格，非负 |
| `publisher` | VARCHAR | 出版社，非空 |
| `publish_time` | DATE / DATETIME | 出版时间 |

> 以上字段说明与 `schema.sql` 一致；脚本已在隔离 MySQL 8.0.42 上执行验证，用于其他环境前请再复核。

## 配置与启动

```bash
# 1. 生成后端配置
cp src/main/resources/application-example.yml src/main/resources/application.yml
# 在 application.yml 中填写 DB_PASSWORD（必要时覆盖 DB_URL / DB_USERNAME）

# 2. 启动后端 → http://localhost:8080
./mvnw spring-boot:run

# 3. 启动前端 → http://localhost:5173
cd library-manage-frontend
npm install
npm run dev
```

可直接访问：

- `http://localhost:8080/user.html`：单页示例（依赖已恢复的 `static/js/vue.esm-browser.js` 与 `axios.min.js`）
- `http://localhost:8080/page/table`：服务端渲染表格
- `http://localhost:8080/book/list`：图书列表 JSON

前端开发服务器把 `/book` 代理到 `http://localhost:8080`。

## 测试与构建

```bash
# 后端（上下文加载测试需要本机 MySQL 与可用的 application.yml）
./mvnw test

# 前端
cd library-manage-frontend
npm ci
npm run build
```

本次维护分支实测（2026-12-09）：`schema.sql` 在隔离 MySQL 8.0.42 上执行成功；后端启动、`/book` 基础 CRUD、`/page/table`、`/user.html` 验证通过；前端 `npm ci` 与 `npm run build` 通过。后端 `LibraryManageApplicationTests`（上下文加载）未单独执行。

## 安全说明与已知限制

- 项目没有引入 Spring Security，接口无鉴权，仅适合本地课程演示，不应直接部署到公网。
- `schema.sql` 为参考建表脚本，已在隔离 MySQL 8.0.42 上执行验证，未在原开发库执行。
- 真实数据库口令只存在于本地 `application.yml`（已被 `.gitignore` 排除），仓库只提供 `application-example.yml`。
- 前端依赖与静态资源均为公开库文件，不含个人信息。

## 本次治理（2026-12-09）

- 恢复此前被过度剔除的文件：`mvnw`、`mvnw.cmd`、`.mvn/wrapper/maven-wrapper.properties`、`static/js/axios.min.js`、`static/js/vue.esm-browser.js`，修复 `user.html` 引用缺失资源导致页面不可用的问题。
- 新增 `README.md` 与 `application-example.yml`；`.gitignore` 增加示例配置例外。
- 新增 `src/main/resources/schema.sql` 参考建表脚本，并在隔离 MySQL 8.0.42 上执行验证。
- 未修改业务代码，未升级依赖大版本；维护分支已推送到远端。

## 许可证

本仓库暂未提供 `LICENSE` 文件，默认保留所有权利（All Rights Reserved）。未经作者许可，不得复制、分发或用于商业用途；本项目仅适合课程展示与本地演示，不应表述为可直接部署的生产级系统。许可证策略待作者最终确认。

第三方组件的许可与版权声明见 [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md)。
