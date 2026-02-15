# YTestAiDemo

## 项目简介

YTestAiDemo 是一个基于 Spring Boot 的 AI 测试项目，提供了完整的用户管理功能和 API 接口。

## 技术栈

- **Spring Boot**: 2.5.12
- **MyBatis Plus**: 3.4.3.4
- **Knife4j**: 2.0.3 (Swagger3)
- **MySQL**: 8.0+
- **Lombok**: 1.18.20

## 项目结构

```
YTestAiDemo/
├── src/
│   ├── main/
│   │   ├── java/com/ytest/
│   │   │   ├── entity/          # 实体类
│   │   │   ├── mapper/          # Mapper接口
│   │   │   ├── service/         # Service接口
│   │   │   ├── service/impl/    # Service实现类
│   │   │   ├── controller/      # Controller类
│   │   │   ├── config/          # 配置类
│   │   │   └── YTestAiDemoApplication.java  # 启动类
│   │   └── resources/
│   │       ├── mapper/          # MyBatis XML文件
│   │       ├── application.yml  # 应用配置
│   │       └── init.sql         # 数据库初始化SQL
│   └── test/
└── pom.xml                      # Maven配置文件
```

## 功能模块

### 用户管理

- 用户列表分页查询
- 用户详情查询
- 用户新增
- 用户更新
- 用户删除
- 根据用户名查询用户

## 快速开始

### 1. 环境准备

- JDK 1.8+
- Maven 3.6+
- MySQL 8.0+

### 2. 数据库配置

1. 创建数据库：
   ```sql
   CREATE DATABASE IF NOT EXISTS ytest DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

2. 导入初始化SQL：
   ```bash
   mysql -u root -p ytest < src/main/resources/init.sql
   ```

3. 修改数据库连接配置（src/main/resources/application.yml）：
   ```yaml
   spring:
     datasource:
       driver-class-name: com.mysql.cj.jdbc.Driver
       url: jdbc:mysql://localhost:3306/ytest?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true
       username: root
       password: 123456
   ```

### 3. 项目构建

```bash
mvn clean install
```

### 4. 项目运行

```bash
mvn spring-boot:run
```

或直接运行 `YTestAiDemoApplication.java` 类。

## API文档

项目使用 Knife4j 作为 API 文档工具，启动项目后访问：

```
http://localhost:8080/doc.html
```

## 测试账户

| 用户名 | 密码 | 角色 |
|--------|------|------|
| admin  | 123456 | 管理员 |
| user1  | 123456 | 普通用户 |
| user2  | 123456 | 普通用户 |

## 开发说明

### 1. 代码生成

项目使用 MyBatis Plus 代码生成器（需单独配置）。

### 2. 日志配置

默认使用 Spring Boot 日志配置，可在 `application.yml` 中修改。

### 3. 异常处理

可在 `controller` 包下创建统一异常处理器。

## 许可证

MIT
