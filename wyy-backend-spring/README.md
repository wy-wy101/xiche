# 洗车预约系统 - Spring Boot后端

这是一个基于Spring Boot的洗车预约系统后端，提供用户管理、套餐查询、订单管理等功能。

## 技术栈

- **框架**: Spring Boot 3.2.0
- **数据库**: MySQL 8.0
- **认证**: JWT (JSON Web Token)
- **密码加密**: BCrypt
- **构建工具**: Maven

## 功能特性

### 用户管理
- 用户注册 (手机号、邮箱唯一性校验)
- 用户登录 (JWT认证)
- 用户信息查询和更新
- 密码修改

### 套餐管理
- 获取所有洗车套餐信息

### 订单管理
- 创建预约订单
- 查询用户订单列表
- 更新订单状态 (已预约 -> 已完成)
- 删除订单

## API接口

### 用户相关接口
- `POST /api/register` - 用户注册
- `POST /api/login` - 用户登录
- `GET /api/user/profile` - 获取用户信息
- `PUT /api/user/profile` - 更新用户信息
- `PUT /api/user/change-password` - 修改密码

### 套餐相关接口
- `GET /api/packages` - 获取所有套餐

### 订单相关接口
- `GET /api/orders` - 获取用户订单列表
- `POST /api/orders` - 创建订单
- `PUT /api/orders/{orderId}/status` - 更新订单状态
- `DELETE /api/orders/{orderId}` - 删除订单

## 环境要求

- Java 17+
- MySQL 8.0+
- Maven 3.6+

## 安装和运行

### 1. 数据库配置

确保MySQL服务运行，并创建数据库：

```sql
CREATE DATABASE xiche CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 2. 配置数据库连接

编辑 `src/main/resources/application.yml` 文件中的数据库配置：

```yaml
spring:
  datasource:
    url: jdbc:mysql://your-host:3306/xiche?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
    username: your-username
    password: your-password
```

### 3. 编译和运行

```bash
# 编译项目
mvn clean compile

# 运行项目
mvn spring-boot:run
```

服务将在 `http://localhost:8080` 启动。

## 项目结构

```
src/main/java/com/wysmxc/washcar/
├── WashCarApplication.java          # 主应用类
├── config/                          # 配置类
│   ├── SecurityConfig.java          # Spring Security配置
│   ├── JwtAuthenticationFilter.java # JWT认证过滤器
│   ├── UserIdArgumentResolver.java  # 用户ID参数解析器
│   ├── GlobalExceptionHandler.java  # 全局异常处理器
│   └── WebConfig.java               # Web配置
├── controller/                      # Controller层
│   ├── UserController.java
│   ├── PackageController.java
│   └── OrderController.java
├── service/                         # Service层
│   ├── UserService.java
│   ├── PackageService.java
│   └── OrderService.java
├── repository/                      # Repository层
│   ├── UserRepository.java
│   ├── PackageRepository.java
│   └── OrderRepository.java
├── entity/                          # 实体类
│   ├── User.java
│   ├── Package.java
│   └── Order.java
├── dto/                             # 数据传输对象
│   ├── UserDTO.java
│   ├── UserRegisterDTO.java
│   ├── UserLoginDTO.java
│   ├── UserUpdateDTO.java
│   ├── ChangePasswordDTO.java
│   ├── PackageDTO.java
│   ├── OrderDTO.java
│   ├── OrderCreateDTO.java
│   ├── OrderStatusDTO.java
│   └── ApiResponse.java
└── util/                            # 工具类
    ├── JwtUtil.java
    └── PasswordUtil.java
```

## JWT认证

API使用JWT进行身份认证。在请求需要认证的接口时，需要在请求头中包含：

```
Authorization: Bearer <your-jwt-token>
```

## 数据验证

所有API请求都会进行数据验证，包括：
- 必填字段校验
- 格式校验（手机号、邮箱、密码长度等）
- 业务逻辑校验（预约时间不能是过去时间等）

## 错误处理

API返回统一的错误响应格式：

```json
{
  "success": false,
  "message": "错误描述",
  "data": null
}
```

## CORS配置

已配置允许所有域名跨域访问，生产环境请根据需要调整。







