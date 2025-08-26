# 硅谷小智 - 开发指南

## 🎯 开发概述

本指南为开发者提供详细的开发说明，包括代码结构、开发规范、扩展方法等。

## 📁 代码结构详解

### 1. 核心模块

#### Assistant 模块 (`assistant/`)
```java
// 智能助手接口定义
public interface XiaozhiAgent {
    @SystemMessage(fromResource = "xiaozhi-prompt-template.txt")
    Flux<String> chat(@MemoryId Long memoryId, @UserMessage String userMessage);
}
```

**关键特性**:
- **@AiService**: LangChain4j 自动装配注解
- **流式输出**: 使用 `Flux<String>` 实现实时响应
- **聊天记忆**: 通过 `@MemoryId` 标识会话
- **系统提示**: 从资源文件加载系统消息

#### Tools 模块 (`tools/`)
```java
@Component
public class AppointmentTools {
    @Tool(name = "预约挂号", value = "根据参数进行预约挂号")
    public String bookAppointment(Appointment appointment) {
        // 业务逻辑实现
    }
}
```

**开发要点**:
- **@Tool**: 定义工具名称和描述
- **参数验证**: 确保输入参数的有效性
- **错误处理**: 优雅处理异常情况
- **业务逻辑**: 实现具体的业务功能

#### Config 模块 (`config/`)
```java
@Configuration
public class XiaozhiAgentConfig {
    @Bean
    public ChatMemoryProvider chatMemoryProviderXiaozhi() {
        return memoryId -> MessageWindowChatMemory
                .builder()
                .id(memoryId)
                .maxMessages(10)
                .chatMemoryStore(mongoChatMemoryStore)
                .build();
    }
}
```

**配置要点**:
- **Bean 定义**: 配置各种 LangChain4j 组件
- **依赖注入**: 管理组件间的依赖关系
- **参数调优**: 根据实际需求调整配置参数

### 2. 数据层设计

#### Entity 设计
```java
@Data
@TableName("appointment")
public class Appointment {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String username;
    private String idCard;
    private String department;
    private String date;
    private String time;
    private String doctorName;
}
```

#### Service 层设计
```java
public interface AppointmentService extends IService<Appointment> {
    Appointment getOne(Appointment appointment);
}
```

**设计原则**:
- **接口分离**: 定义清晰的接口边界
- **单一职责**: 每个服务专注于特定业务领域
- **扩展性**: 便于后续功能扩展

## 🛠️ 开发环境设置

### 1. IDE 配置

#### IntelliJ IDEA 推荐配置
```xml
<!-- .idea/codeStyles/Project.xml -->
<component name="ProjectCodeStyleConfiguration">
  <code_scheme name="Project" version="173">
    <JavaCodeStyleSettings>
      <option name="IMPORT_LAYOUT_TABLE">
        <value>
          <package name="java" withSubpackages="true" static="false" />
          <package name="javax" withSubpackages="true" static="false" />
          <emptyLine />
          <package name="org" withSubpackages="true" static="false" />
          <package name="com" withSubpackages="true" static="false" />
          <emptyLine />
          <package name="" withSubpackages="true" static="false" />
        </value>
      </option>
    </JavaCodeStyleSettings>
  </code_scheme>
</component>
```

#### VS Code 推荐扩展
```json
{
  "extensions": [
    "vscjava.vscode-java-pack",
    "redhat.java",
    "vscjava.vscode-maven",
    "vscjava.vscode-spring-boot-dashboard"
  ]
}
```

### 2. 代码格式化

#### Maven 插件配置
```xml
<plugin>
  <groupId>com.coveo</groupId>
  <artifactId>fmt-maven-plugin</artifactId>
  <version>2.12</version>
  <configuration>
    <style>google</style>
  </configuration>
</plugin>
```

#### 格式化命令
```bash
# 格式化代码
mvn fmt:format

# 检查代码格式
mvn fmt:check
```

## 📝 开发规范

### 1. 命名规范

#### 类命名
- **Controller**: `XxxController`
- **Service**: `XxxService`, `XxxServiceImpl`
- **Mapper**: `XxxMapper`
- **Entity**: `Xxx` (直接使用业务名称)
- **Config**: `XxxConfig`
- **Tools**: `XxxTools`

#### 方法命名
- **查询**: `getXxx`, `queryXxx`, `findXxx`
- **创建**: `createXxx`, `addXxx`, `saveXxx`
- **更新**: `updateXxx`, `modifyXxx`
- **删除**: `deleteXxx`, `removeXxx`
- **工具方法**: 使用动词开头，如 `bookAppointment`

#### 变量命名
- **常量**: `UPPER_SNAKE_CASE`
- **变量**: `camelCase`
- **包名**: `lowercase`

### 2. 注释规范

#### 类注释
```java
/**
 * 预约服务接口
 * 
 * @author perry
 * @description 处理预约相关的业务逻辑
 * @date 2025/8/25 19:28
 */
public interface AppointmentService extends IService<Appointment> {
    // 方法定义
}
```

#### 方法注释
```java
/**
 * 根据条件查询预约记录
 * 
 * @param appointment 查询条件
 * @return 预约记录，如果不存在返回 null
 */
Appointment getOne(Appointment appointment);
```

#### 工具方法注释
```java
@Tool(name = "预约挂号", value = "根据用户提供的信息进行预约挂号操作")
public String bookAppointment(Appointment appointment) {
    // 实现逻辑
}
```

### 3. 异常处理

#### 统一异常处理
```java
@ControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception e) {
        log.error("系统异常", e);
        return ResponseEntity.status(500).body("系统异常，请稍后重试");
    }
}
```

#### 业务异常定义
```java
public class BusinessException extends RuntimeException {
    private final String errorCode;
    
    public BusinessException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }
}
```

## 🔧 功能扩展指南

### 1. 添加新的工具

#### 步骤 1: 创建工具类
```java
@Component
public class NewTools {
    
    @Autowired
    private SomeService someService;
    
    @Tool(name = "新功能", value = "新功能的详细描述")
    public String newFunction(@P("参数1") String param1, 
                             @P("参数2") String param2) {
        // 实现逻辑
        return "执行结果";
    }
}
```

#### 步骤 2: 配置工具
```java
@Configuration
public class NewToolsConfig {
    
    @Bean
    public NewTools newTools() {
        return new NewTools();
    }
}
```

#### 步骤 3: 注册到 AI 服务
```java
@AiService(
    tools = {"appointmentTools", "newTools"}  // 添加新工具
)
public interface XiaozhiAgent {
    // 方法定义
}
```

### 2. 扩展知识库

#### 步骤 1: 添加文档
```bash
# 在 doc/rag/ 目录下添加新的 Markdown 文档
cp new_knowledge.md doc/rag/
```

#### 步骤 2: 更新配置
```java
@Bean
ContentRetriever contentRetrieverXiaozhi() {
    // 添加新文档路径
    String newDocPath = Paths.get("doc/rag/new_knowledge.md").toAbsolutePath().toString();
    Document newDocument = FileSystemDocumentLoader.loadDocument(newDocPath);
    
    List<Document> documents = Arrays.asList(
        document1, document2, document3, newDocument  // 包含新文档
    );
    
    // 其余配置保持不变
}
```

### 3. 添加新的 API 接口

#### 步骤 1: 创建 Controller
```java
@RestController
@RequestMapping("/api/v1")
public class NewController {
    
    @Autowired
    private NewService newService;
    
    @PostMapping("/new-endpoint")
    public ResponseEntity<String> newEndpoint(@RequestBody NewRequest request) {
        String result = newService.process(request);
        return ResponseEntity.ok(result);
    }
}
```

#### 步骤 2: 创建 DTO
```java
@Data
public class NewRequest {
    private String field1;
    private String field2;
}
```

#### 步骤 3: 实现 Service
```java
@Service
public class NewService {
    
    public String process(NewRequest request) {
        // 业务逻辑实现
        return "处理结果";
    }
}
```

## 🧪 测试指南

### 1. 单元测试

#### 测试结构
```java
@SpringBootTest
class NewServiceTest {
    
    @Autowired
    private NewService newService;
    
    @Test
    void testNewFunction() {
        // 准备测试数据
        NewRequest request = new NewRequest();
        request.setField1("test1");
        request.setField2("test2");
        
        // 执行测试
        String result = newService.process(request);
        
        // 验证结果
        assertNotNull(result);
        assertEquals("expected", result);
    }
}
```

#### 测试命名规范
- **测试类**: `XxxTest`
- **测试方法**: `testXxx` 或 `shouldXxx_whenYyy_thenZzz`

### 2. 集成测试

#### AI 服务测试
```java
@SpringBootTest
class XiaozhiAgentTest {
    
    @Autowired
    private XiaozhiAgent xiaozhiAgent;
    
    @Test
    void testChat() {
        Flux<String> response = xiaozhiAgent.chat(1L, "你好");
        
        StepVerifier.create(response)
            .expectNextMatches(text -> text.contains("你好"))
            .verifyComplete();
    }
}
```

### 3. 端到端测试

#### API 测试
```java
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ApiIntegrationTest {
    
    @Autowired
    private TestRestTemplate restTemplate;
    
    @Test
    void testChatEndpoint() {
        ChatForm request = new ChatForm();
        request.setMemoryId(1L);
        request.setMessage("测试消息");
        
        ResponseEntity<String> response = restTemplate.postForEntity(
            "/xiaozhi/chat", request, String.class);
        
        assertEquals(200, response.getStatusCodeValue());
    }
}
```

## 🔍 调试技巧

### 1. 日志配置

#### 开发环境日志
```yaml
logging:
  level:
    com.perry.langchain4j: debug
    dev.langchain4j: debug
    org.springframework.web: debug
```

#### 生产环境日志
```yaml
logging:
  level:
    com.perry.langchain4j: info
    dev.langchain4j: warn
    org.springframework.web: warn
```

### 2. 断点调试

#### 关键断点位置
- **Controller 入口**: 验证请求参数
- **Service 层**: 检查业务逻辑
- **Tools 方法**: 验证工具调用
- **AI 服务**: 检查 AI 响应

### 3. 性能监控

#### 添加性能日志
```java
@Slf4j
public class PerformanceAspect {
    
    @Around("@annotation(org.springframework.web.bind.annotation.RequestMapping)")
    public Object logPerformance(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long endTime = System.currentTimeMillis();
        
        log.info("方法 {} 执行时间: {}ms", 
                joinPoint.getSignature().getName(), 
                endTime - startTime);
        
        return result;
    }
}
```

## 📦 部署准备

### 1. 打包配置

#### Maven 打包
```xml
<plugin>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-maven-plugin</artifactId>
  <configuration>
    <executable>true</executable>
    <jvmArguments>-Xmx2g -Xms1g</jvmArguments>
  </configuration>
</plugin>
```

#### 打包命令
```bash
# 清理并打包
mvn clean package -DskipTests

# 运行打包后的应用
java -jar target/langchain4j-1.0.0-SNAPSHOT.jar
```

### 2. 环境配置

#### 生产环境配置
```yaml
# application-prod.yml
spring:
  profiles: prod
  datasource:
    url: jdbc:mysql://prod-db:3306/guiguxiaozhi
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}
  data:
    mongodb:
      uri: mongodb://prod-mongo:27017/chat_memory_db

logging:
  level:
    root: warn
    com.perry.langchain4j: info
```

### 3. 健康检查

#### 健康检查端点
```bash
# 应用健康状态
curl http://localhost:8080/actuator/health

# 详细信息
curl http://localhost:8080/actuator/info

# 指标信息
curl http://localhost:8080/actuator/metrics
```

## 🤝 贡献指南

### 1. 代码提交

#### 提交信息格式
```
<type>(<scope>): <subject>

<body>

<footer>
```

#### 类型说明
- **feat**: 新功能
- **fix**: 修复 bug
- **docs**: 文档更新
- **style**: 代码格式调整
- **refactor**: 代码重构
- **test**: 测试相关
- **chore**: 构建过程或辅助工具的变动

### 2. Pull Request 流程

1. **Fork 项目**
2. **创建功能分支**
3. **提交代码**
4. **运行测试**
5. **提交 PR**
6. **代码审查**
7. **合并代码**

### 3. 代码审查要点

- **功能正确性**: 确保功能按预期工作
- **代码质量**: 遵循编码规范
- **测试覆盖**: 包含必要的测试
- **文档更新**: 更新相关文档
- **性能影响**: 评估性能影响

---

**开发原则**: 简洁、可读、可维护、可测试
