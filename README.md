# 知识库查询系统 - 后端

> 基于 Kotlin Spring Boot 的知识库 API 服务

## 技术栈

- **Kotlin** - 后端语言
- **Spring Boot 3.2** - Java 框架
- **Spring Data JPA** - ORM 框架
- **MySQL** - 关系型数据库
- **Maven** - 项目构建工具

## 功能特性

- 📝 笔记列表查询（支持分类筛选、关键字搜索）
- 📄 分页支持
- 📚 分类列表查询
- 🔍 笔记详情查询
- 🌐 RESTful API 设计
- 🔄 跨域支持

## 项目结构

```
backend/
├── src/main/
│   ├── kotlin/com/knowledgebase/
│   │   ├── KnowledgeBaseApplication.kt    # 启动类
│   │   ├── controller/
│   │   │   └── NoteController.kt         # API 控制器
│   │   ├── service/
│   │   │   └── NoteService.kt            # 业务逻辑
│   │   ├── repository/
│   │   │   ├── NoteRepository.kt         # 笔记数据访问
│   │   │   └── CategoryRepository.kt     # 分类数据访问
│   │   └── model/
│   │       ├── Note.kt                   # 笔记实体
│   │       ├── Category.kt               # 分类实体
│   │       └── DTO.kt                    # 数据传输对象
│   └── resources/
│       └── application.yml                # 配置文件
├── pom.xml
└── README.md
```

## 快速开始

### 前置要求

- JDK 17+
- Maven 3.6+

### 启动服务

```bash
cd backend
mvn spring-boot:run
```

服务启动于：http://localhost:8080

## API 接口

### 获取笔记列表

```
GET /api/notes

参数：
- category: 分类筛选（可选）
- keyword: 关键字搜索（可选）
- page: 页码（默认0）
- size: 每页数量（默认10）

响应：
{
  "content": [...],
  "total": 73,
  "page": 0,
  "size": 10,
  "totalPages": 8
}
```

### 获取笔记详情

```
GET /api/notes/{id}
```

### 获取分类列表

```
GET /api/categories
```

## 数据库配置

配置文件：`src/main/resources/application.yml`

```yaml
server:
  port: 8080

spring:
  datasource:
    url: jdbc:mysql://localhost:3306/knowledge_base
    username: root
    password: your_password
```

## 许可证

MIT