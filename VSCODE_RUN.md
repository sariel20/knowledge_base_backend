# VSCode 运行后端指南

## 前置要求
1. 安装 JDK 17（Java 17）
2. 安装 Kotlin 插件（可选，VSCode 通常自带）

## 运行步骤

### 方法1：使用终端命令（推荐）

```bash
# 1. 进入后端目录
cd /Users/mac/Desktop/web/backend

# 2. 设置 Java 17（如果已安装）
export PATH="/usr/local/opt/openjdk@17/bin:$PATH"

# 3. 编译并运行
mvn spring-boot:run
```

### 方法2：VSCode 调试

1. 打开 `/Users/mac/Desktop/web/backend` 文件夹
2. 按 `F5` 或点击"运行和调试"
3. 创建 launch.json 配置：

```json
{
    "version": "0.2.0",
    "configurations": [
        {
            "type": "kotlin",
            "request": "launch",
            "name": "Spring Boot",
            "projectRoot": "${workspaceFolder}",
            "mainClass": "com.knowledgebase.KnowledgeBaseApplicationKt",
            "args": "",
            "jdkPath": "/usr/local/opt/openjdk@17"
        }
    ]
}
```

### 方法3：直接运行 JAR（如果已编译）

```bash
cd /Users/mac/Desktop/web/backend
java -jar target/knowledge-base-backend-1.0.0.jar
```

---

## 如果没有 Java 17

```bash
brew install openjdk@17
```

然后在终端中：
```bash
export PATH="/usr/local/opt/openjdk@17/bin:$PATH"
cd /Users/mac/Desktop/web/backend
mvn spring-boot:run
```