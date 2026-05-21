# Java API 自动化测试框架

基于 **TestNG + RestAssured + Allure** 的接口自动化测试框架，演示分层架构设计和数据驱动测试。

## 技术栈

| 组件 | 版本 | 用途 |
|---|---|---|
| Java | 11 | 语言 |
| Maven | 3+ | 构建工具 |
| TestNG | 7.8.0 | 测试框架 |
| RestAssured | 5.4.0 | HTTP 接口调用 |
| Allure | 2.24.0 | HTML 测试报告 |
| Jackson | 2.16.1 | JSON 序列化 |
| Lombok | 1.18.30 | 减少样板代码 |

## 被测系统

[JSONPlaceholder](https://jsonplaceholder.typicode.com) — 免费公开 REST API，无需鉴权：
- GET /users — 用户列表
- GET /users/{id} — 单用户
- POST /posts — 创建帖子
- GET /posts?userId={id} — 按用户过滤
- DELETE /posts/{id} — 删除帖子

## 项目结构

```
java-api-test-framework/
├── pom.xml                     # Maven 构建配置
├── README.md
└── src/
    ├── main/java/com/aitest/
    │   ├── config/
    │   │   └── Config.java      # 环境配置（base URL、超时）
    │   ├── model/
    │   │   ├── User.java        # 用户模型（含 Address、Company 内部类）
    │   │   └── Post.java        # 帖子模型
    │   └── client/
    │       ├── BaseClient.java  # RestAssured 基础配置
    │       ├── UserClient.java  # 用户接口封装
    │       └── PostClient.java  # 帖子接口封装
    └── test/
        ├── java/com/aitest/
        │   ├── base/
        │   │   └── BaseTest.java  # 测试基类
        │   ├── tests/
        │   │   ├── UserApiTest.java  # 5个用户接口用例
        │   │   └── PostApiTest.java  # 5个帖子接口用例
        │   └── dataprovider/
        │       └── TestDataProvider.java  # 数据驱动
        └── resources/
            └── testng.xml     # TestNG suite（并发执行）
```

## 设计亮点

- **分层架构**：config → model → client → test，职责清晰，可维护性强
- **数据驱动**：通过 TestNG DataProvider 实现多数据集批量测试
- **并发执行**：testng.xml 配置 `parallel="classes" thread-count="2"`
- **Allure 报告**：自动生成带请求/响应详情、截图、统计的 HTML 报告
- **环境可配置**：通过 `System.getProperty("base.url")` 支持多环境切换

## 运行方式

```bash
# 1. 克隆项目
git clone https://github.com/aiyang-birdy/java-api-test-framework.git
cd java-api-test-framework

# 2. 运行测试
mvn test

# 3. 查看 Allure 报告
allure serve target/allure-results
```

## 测试覆盖

| 测试类 | 用例数 | 覆盖接口 |
|---|---|---|
| UserApiTest | 5 | GET /users, GET /users/{id} |
| PostApiTest | 5 | GET /posts, POST /posts, DELETE /posts/{id} |

**总计 10 个用例**，覆盖：状态码断言、字段值断言、响应时间断言、404 异常、数据驱动、JSON Schema 校验。
