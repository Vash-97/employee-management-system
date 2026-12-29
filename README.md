# 企业级人事管理系统（Employee Management System）

一个基于 Spring Boot 开发的企业级人事管理后端项目，实现员工管理、部门管理、用户认证、角色权限控制等功能，并通过 Docker Compose 完成容器化部署。

## 一、项目介绍

本项目是一个基于 Java 的企业人事管理系统，采用 RESTful API 设计风格，主要用于企业员工及部门信息管理。

项目围绕企业后端开发中的常见业务场景，实现了员工与部门管理、多条件动态查询、分页查询、批量调薪、JWT 身份认证、RBAC 角色权限控制等功能。

在工程化方面，项目集成了统一异常处理、参数校验、日志管理、单元测试、Swagger 接口文档，并使用 Docker Compose 编排 Spring Boot 和 MySQL，实现项目容器化部署。

## 二、技术栈

| 技术 | 说明 |
|---|---|
| Java 24 | 开发语言 |
| Spring Boot 4.2.1 | 后端开发框架 |
| Spring MVC | RESTful API 开发 |
| Spring Security | 身份认证与权限控制 |
| MyBatis | ORM / 数据访问框架 |
| MySQL 8.0 | 关系型数据库 |
| JWT | 无状态身份认证 |
| BCrypt | 用户密码加密 |
| JUnit 5 | 单元测试 |
| Mockito | Mock 测试 |
| Swagger / OpenAPI | API 接口文档 |
| SLF4J + Logback | 日志管理 |
| Docker | 容器化 |
| Docker Compose | 多容器编排 |
| Git + GitHub | 版本控制 |

## 三、核心功能

### 1. 员工管理

- 员工信息新增、查询、修改、删除。
- 支持根据多个条件动态查询员工。
- 支持分页查询，返回总记录数、当前页码、每页数量等信息。
- 支持员工与部门信息关联查询。
- 支持批量调薪。

### 2. 部门管理

- 部门信息新增、查询、修改、删除。
- 支持员工与部门之间的关联查询。

### 3. 用户认证

- 用户登录与身份验证。
- 使用 BCrypt 对用户密码进行加密存储。
- 登录成功后生成 JWT Token。
- 通过 JWT 实现无状态身份认证。

### 4. 权限控制

基于 Spring Security 实现 RBAC 角色权限控制。

| 角色 | 权限 |
|---|---|
| ADMIN | 员工和部门信息的查询及管理 |
| USER | 员工和部门信息的查询 |

通过自定义 JWT 认证过滤器解析 Token，并将用户身份和角色信息设置到 Spring Security 上下文中。

对于未认证请求返回 HTTP 401，对于无权限请求返回 HTTP 403。

### 5. 工程化功能

- 使用 DTO 和 Validation 实现请求参数校验。
- 统一异常处理和统一响应格式。
- 使用 SLF4J + Logback 实现日志记录及滚动归档。
- 使用 JUnit 5 + Mockito 对核心业务逻辑进行单元测试。
- 集成 Swagger / OpenAPI，支持接口在线调试和 JWT Bearer Token 认证。
- 使用 Docker Compose 编排 Spring Boot 和 MySQL。

## 四、项目结构

```text
employee-management-system
│
├── src
│   ├── main
│   │   ├── java/com/example/ems
│   │   │   ├── common          # 公共类
│   │   │   ├── config          # 配置类、安全配置
│   │   │   ├── controller      # 控制器
│   │   │   ├── dto             # 数据传输对象
│   │   │   ├── entity          # 实体类
│   │   │   ├── exception       # 异常处理
│   │   │   ├── filter          # JWT 认证过滤器
│   │   │   ├── mapper          # MyBatis 数据访问层
│   │   │   ├── service         # 业务逻辑层
│   │   │   └── util            # JWT 等工具类
│   │   │
│   │   └── resources
│   │       ├── application.properties
│   │       └── logback-spring.xml
│   │
│   └── test                   # 单元测试
│
├── Dockerfile
├── docker-compose.yml
├── .gitignore
└── pom.xml
```

## 五、数据库设计

项目使用 MySQL 8.0 作为关系型数据库，数据库名称为 `ems`。

### 5.1 数据库 ER 图

```mermaid
erDiagram
    departments o|--o{ employees : "包含"
    employees o|--o| sys_user : "关联"

    departments {
        int id PK
        varchar name UK
    }

    employees {
        int id PK
        varchar name
        decimal salary
        int department_id FK
    }

    sys_user {
        bigint id PK
        varchar username UK
        varchar password
        varchar role
        int employee_id FK,UK
        tinyint status
        datetime create_time
        datetime update_time
    }
```

### 5.2 核心数据表

| 数据表 | 说明 |
|---|---|
| departments | 部门信息表，存储部门名称 |
| employees | 员工信息表，存储员工姓名、工资及所属部门 |
| sys_user | 系统用户表，存储登录账号、密码、角色及账号状态 |

### 5.3 表关系说明

1. 部门与员工：一对多关系，一个部门可以关联多名员工，员工可以暂时不关联部门。
2. 员工与系统用户：一对一可选关系，一个员工最多关联一个系统用户，系统用户也可以不绑定员工。

### 5.4 数据库设计要点

- 使用主键保证数据记录的唯一性。
- 使用外键维护员工与部门、系统用户与员工之间的关联关系。
- 使用 UNIQUE 约束保证用户名唯一，以及员工与系统用户关联关系的唯一性。
- 系统用户密码采用 BCrypt 加密存储。

## 六、项目运行

### 1. 环境要求

- JDK 24
- MySQL 8.0+
- Docker Desktop
- Maven（也可以使用 IntelliJ IDEA 内置 Maven）

### 2. 配置数据库

创建 MySQL 数据库：

```sql
CREATE DATABASE ems
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;
```

根据项目数据库设计初始化所需数据表。

配置数据库连接信息：

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ems
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
```

### 3. 配置环境变量

运行项目之前，需要配置：

| 环境变量 | 说明 |
|---|---|
| DB_USERNAME | MySQL 用户名 |
| DB_PASSWORD | MySQL 密码 |
| JWT_SECRET | JWT 签名密钥 |

不要将真实密码、JWT_SECRET 等敏感信息提交到 GitHub。

### 4. 启动项目

使用 IntelliJ IDEA 打开项目，等待 Maven 依赖加载完成。

通过 Maven Lifecycle 执行 `package`，生成 Spring Boot 可执行 JAR。

然后运行项目主启动类。

## 七、Docker 部署

项目使用 Docker Compose 编排 Spring Boot 应用和 MySQL 数据库。

### 1. 配置环境变量

在项目根目录创建 `.env` 文件：

```properties
MYSQL_ROOT_PASSWORD=your_mysql_password
JWT_SECRET=your_jwt_secret
```

请使用自己的安全密码和足够长度的随机 JWT 密钥，不要提交 `.env` 文件。

### 2. 构建并启动容器

确保已经完成 JAR 打包，并且数据库表已经初始化。

执行：

```bash
docker compose up -d --build
```

### 3. 查看容器状态

```bash
docker compose ps
```

### 4. 查看应用日志

```bash
docker compose logs -f app
```

### 5. 停止容器

```bash
docker compose down
```

项目使用 Docker Volume 持久化 MySQL 数据。停止容器时不要随意使用 `docker compose down -v`，以免删除数据库卷。

## 八、Swagger 接口文档

项目集成 Swagger / OpenAPI，支持在线查看接口文档和调试 RESTful API。

项目启动后访问：

**Swagger UI：**

http://localhost:8080/swagger-ui/index.html

**OpenAPI JSON：**

http://localhost:8080/v3/api-docs

Swagger 支持 JWT Bearer Token 认证，可以登录获取 Token 后，通过 Authorize 功能进行授权接口测试。

## 九、项目亮点

1. **JWT + Spring Security 认证授权：** 自定义 JWT 过滤器，实现无状态身份认证和 ADMIN / USER 角色权限控制。
2. **动态 SQL 与分页查询：** 基于 MyBatis 实现多条件动态查询、分页及关联查询。
3. **统一异常处理：** 统一处理业务异常和请求参数校验异常，规范 API 响应格式。
4. **业务测试：** 使用 JUnit 5 和 Mockito 对核心 Service 业务逻辑进行单元测试。
5. **接口文档：** 集成 Swagger / OpenAPI，支持 JWT 认证和在线接口调试。
6. **容器化部署：** 使用 Dockerfile 构建 Spring Boot 镜像，通过 Docker Compose 编排应用和 MySQL，并使用 Volume 实现数据持久化。

## 十、项目地址

GitHub：

https://github.com/Vash-97/employee-management-system

---

**项目名称：** 企业级人事管理系统（Employee Management System）

**项目类型：** Java 后端实战项目

**主要技术：** Java、Spring Boot、Spring Security、MyBatis、MySQL、JWT、Docker

## 十一、项目运行截图

### Swagger API 接口文档

![Swagger API](docs/images/swagger-api.png)

### 员工查询接口响应

![员工查询](docs/images/employee-query.png)

### Docker 容器运行状态

![Docker Containers](docs/images/docker-containers.png)