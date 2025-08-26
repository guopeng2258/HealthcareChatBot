# 硅谷小智 - 快速开始指南

## 🎯 项目简介

硅谷小智是一个基于 LangChain4j 的医疗智能助手系统，具备以下核心功能：

- 🤖 **智能对话**: 基于通义千问大模型的自然语言交互
- 🔍 **知识检索**: RAG 检索增强生成，提供准确的医疗信息
- 🛠️ **工具调用**: 支持预约挂号、取消预约等医疗业务操作
- 💾 **聊天记忆**: MongoDB 持久化聊天历史记录
- ⚡ **流式输出**: 实时流式响应，提升用户体验

## 📋 前置要求

### 系统要求
- **操作系统**: Windows 10+, macOS 10.14+, Ubuntu 18.04+
- **Java版本**: JDK 17 或更高版本
- **内存**: 至少 4GB RAM
- **磁盘空间**: 至少 2GB 可用空间

### 必需软件
- **Java**: OpenJDK 17 或 Oracle JDK 17
- **Maven**: 3.6+ 版本
- **MySQL**: 8.0+ 版本
- **MongoDB**: 4.4+ 版本

### API密钥
- **阿里云通义千问**: 需要 DASH_SCOPE_API_KEY

## 🚀 快速安装

### 1. 克隆项目
```bash
# 克隆项目到本地
git clone <repository-url>
cd langchain4j

# 验证项目结构
ls -la
```

### 2. 环境准备

#### 安装 Java 17
```bash
# Ubuntu/Debian
sudo apt update
sudo apt install openjdk-17-jdk

# macOS (使用 Homebrew)
brew install openjdk@17

# Windows
# 下载并安装 OpenJDK 17 from https://adoptium.net/

# 验证安装
java -version
```

#### 安装 Maven
```bash
# Ubuntu/Debian
sudo apt install maven

# macOS
brew install maven

# Windows
# 下载并安装 Maven from https://maven.apache.org/

# 验证安装
mvn -version
```

#### 安装 MySQL
```bash
# Ubuntu/Debian
sudo apt install mysql-server

# macOS
brew install mysql

# Windows
# 下载并安装 MySQL from https://dev.mysql.com/

# 启动 MySQL 服务
sudo systemctl start mysql  # Linux
brew services start mysql   # macOS
```

#### 安装 MongoDB
```bash
# Ubuntu/Debian
sudo apt install mongodb

# macOS
brew install mongodb-community

# Windows
# 下载并安装 MongoDB from https://www.mongodb.com/

# 启动 MongoDB 服务
sudo systemctl start mongod  # Linux
brew services start mongodb-community  # macOS
```

### 3. 配置环境变量
```bash
# 设置阿里云通义千问 API 密钥
export DASH_SCOPE_API_KEY=your_dashscope_api_key_here

# 验证环境变量
echo $DASH_SCOPE_API_KEY
```

### 4. 数据库初始化

#### MySQL 数据库设置
```bash
# 登录 MySQL
mysql -u root -p

# 创建数据库
CREATE DATABASE guiguxiaozhi CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

# 创建用户（可选）
CREATE USER 'xiaozhi'@'localhost' IDENTIFIED BY 'xiaozhi123';
GRANT ALL PRIVILEGES ON guiguxiaozhi.* TO 'xiaozhi'@'localhost';
FLUSH PRIVILEGES;

# 退出 MySQL
EXIT;
```

#### 执行初始化脚本
```bash
# 执行数据库初始化脚本
mysql -u root -p guiguxiaozhi < doc/sql/init.sql

# 验证表创建
mysql -u root -p -e "USE guiguxiaozhi; SHOW TABLES;"
```

### 5. 应用配置

#### 修改数据库配置
编辑 `src/main/resources/application.yml` 文件，根据你的数据库设置修改配置：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/guiguxiaozhi?useUnicode=true&characterEncoding=utf-8&zeroDateTimeBehavior=convertToNull&transformedBitIsBoolean=true&allowPublicKeyRetrieval=true&useSSL=false&allowMultiQueries=true&useJDBCCompliant
    username: root  # 或你创建的用户名
    password: your_password  # 你的数据库密码
  data:
    mongodb:
      uri: mongodb://localhost:27017/chat_memory_db
```

### 6. 编译和启动

#### 编译项目
```bash
# 清理并编译
mvn clean compile

# 运行测试（可选）
mvn test
```

#### 启动应用
```bash
# 启动应用
mvn spring-boot:run

# 或者打包后运行
mvn clean package
java -jar target/langchain4j-1.0.0-SNAPSHOT.jar
```

### 7. 验证启动

#### 检查应用状态
```bash
# 健康检查
curl http://localhost:8080/actuator/health

# 预期响应
{
  "status": "UP"
}
```

#### 访问 API 文档
打开浏览器访问：http://localhost:8080/doc.html

## 🧪 功能测试

### 1. 基础对话测试
```bash
# 发送测试消息
curl -X POST http://localhost:8080/xiaozhi/chat \
  -H "Content-Type: application/json" \
  -d '{
    "memoryId": 1,
    "message": "你好，我是小智"
  }'
```

### 2. 医疗咨询测试
```bash
# 测试医疗咨询
curl -X POST http://localhost:8080/xiaozhi/chat \
  -H "Content-Type: application/json" \
  -d '{
    "memoryId": 1,
    "message": "我想了解神经内科的相关信息"
  }'
```

### 3. 预约挂号测试
```bash
# 测试预约功能
curl -X POST http://localhost:8080/xiaozhi/chat \
  -H "Content-Type: application/json" \
  -d '{
    "memoryId": 1,
    "message": "我想预约神经内科的号，时间是明天上午"
  }'
```

## 🔧 常见问题解决

### 1. 端口占用问题
```bash
# 查看端口占用
lsof -i :8080

# 杀死占用进程
kill -9 <PID>

# 或者修改端口
# 编辑 application.yml 中的 server.port
```

### 2. 数据库连接失败
```bash
# 检查 MySQL 服务状态
sudo systemctl status mysql

# 检查 MongoDB 服务状态
sudo systemctl status mongod

# 检查数据库连接
mysql -u root -p -e "SELECT 1;"
```

### 3. API 密钥问题
```bash
# 检查环境变量
echo $DASH_SCOPE_API_KEY

# 重新设置环境变量
export DASH_SCOPE_API_KEY=your_new_api_key

# 重启应用
mvn spring-boot:run
```

### 4. 内存不足问题
```bash
# 增加 JVM 内存
mvn spring-boot:run -Dspring-boot.run.jvmArguments="-Xmx2g -Xms1g"

# 或者修改 MAVEN_OPTS
export MAVEN_OPTS="-Xmx2g -Xms1g"
```

## 📚 下一步

### 1. 学习项目结构
- 阅读 [README.md](README.md) 了解项目概述
- 查看 [ARCHITECTURE.md](ARCHITECTURE.md) 了解系统架构
- 探索 `src/main/java` 目录了解代码结构

### 2. 自定义配置
- 修改 `xiaozhi-prompt-template.txt` 自定义助手角色
- 添加新的工具到 `tools` 包
- 扩展知识库文档到 `doc/rag` 目录

### 3. 开发新功能
- 添加新的 API 接口
- 实现新的业务工具
- 集成其他大模型

### 4. 部署生产环境
- 配置生产环境参数
- 设置监控和日志
- 配置负载均衡

## 🆘 获取帮助

### 文档资源
- [项目文档](README.md)
- [架构文档](ARCHITECTURE.md)
- [API 文档](http://localhost:8080/doc.html)

### 社区支持
- 提交 Issue: [GitHub Issues](repository-issues-url)
- 讨论交流: [GitHub Discussions](repository-discussions-url)

### 联系方式
- 项目维护者: Perry
- 邮箱: [your-email@example.com]

---

**提示**: 如果遇到问题，请先查看常见问题解决部分，如果问题仍然存在，请提交 Issue 或联系项目维护者。
