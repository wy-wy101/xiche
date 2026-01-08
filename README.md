# 洗车预约系统 (Java Spring Boot + Vue)

这是一个完整的洗车预约系统，使用Java Spring Boot作为后端，Vue.js作为前端，提供用户注册登录、套餐查询、预约服务等功能。

## 技术栈

### 后端 (Spring Boot)
- **框架**: Spring Boot 3.2.0
- **数据库**: MySQL 8.0
- **认证**: JWT (JSON Web Token)
- **密码加密**: BCrypt
- **构建工具**: Maven

### 前端 (Vue.js)
- **框架**: Vue 3.5.25
- **UI框架**: Element Plus
- **状态管理**: Pinia
- **路由**: Vue Router 4
- **样式**: Tailwind CSS
- **构建工具**: Vite
- **HTTP客户端**: Axios

## 快速开始

### 环境要求
- Java 17+
- Node.js 20+
- MySQL 8.0+
- Maven 3.6+

### 一键启动 (推荐)

**Windows用户:**
```bash
# 双击运行 start.bat 文件
start.bat
```

**Linux/Mac用户:**
```bash
# 给脚本执行权限并运行
chmod +x start.sh
./start.sh
```

### 手动启动

### 1. 数据库准备

确保MySQL服务正在运行，然后执行以下步骤：

```sql
-- 创建数据库
CREATE DATABASE xiche CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

然后运行项目根目录下的数据库初始化脚本：

```bash
mysql -u root -p xiche < database-init.sql
```

或者直接在MySQL客户端中运行 `database-init.sql` 文件中的SQL语句。

**注意**: 如果你的MySQL用户名和密码不是默认的root/123456，请修改 `wyy-backend-spring/src/main/resources/application.yml` 中的数据库配置。

### 2. 后端运行

```bash
cd wyy-backend-spring

# 编译项目
mvn clean compile

# 运行后端服务
mvn spring-boot:run
```

后端服务将在 `http://localhost:8081` 启动。

### 3. 前端运行

```bash
cd wyy-frontend

# 安装依赖
npm install

# 运行前端开发服务器
npm run dev
```

前端将在 `http://localhost:5196` 启动。

## 功能特性

### 用户管理
- ✅ 用户注册 (手机号、邮箱唯一性校验)
- ✅ 用户登录 (JWT认证)
- ✅ 用户信息查询和更新
- ✅ 密码修改

### 套餐管理
- ✅ 获取所有洗车套餐信息

### 订单管理
- ✅ 创建预约订单
- ✅ 查询用户订单列表
- ✅ 更新订单状态 (已预约 -> 已完成)
- ✅ 删除订单

## API接口

所有API都在 `/api` 路径下：

### 用户接口
- `POST /api/register` - 用户注册
- `POST /api/login` - 用户登录
- `GET /api/user/profile` - 获取用户信息
- `PUT /api/user/profile` - 更新用户信息
- `PUT /api/user/change-password` - 修改密码

### 套餐接口
- `GET /api/packages` - 获取所有套餐

### 订单接口
- `GET /api/orders` - 获取用户订单列表
- `POST /api/orders` - 创建订单
- `PUT /api/orders/{orderId}/status` - 更新订单状态
- `DELETE /api/orders/{orderId}` - 删除订单

## 项目结构

```
wash-car/
├── wyy-backend-spring/          # Spring Boot后端
│   ├── src/main/java/com/wysmxc/washcar/
│   │   ├── WashCarApplication.java    # 主应用类
│   │   ├── config/                    # 配置类
│   │   ├── controller/                # 控制器
│   │   ├── service/                   # 业务逻辑
│   │   ├── repository/                # 数据访问
│   │   ├── entity/                    # 实体类
│   │   ├── dto/                       # 数据传输对象
│   │   └── util/                      # 工具类
│   ├── src/main/resources/
│   │   └── application.yml            # 配置文件
│   └── pom.xml                        # Maven配置
│
├── wyy-frontend/                      # Vue前端
│   ├── src/
│   │   ├── api/                       # API接口封装
│   │   ├── components/                # Vue组件
│   │   ├── views/                     # 页面视图
│   │   ├── stores/                    # Pinia状态管理
│   │   ├── router/                    # 路由配置
│   │   └── utils/                     # 工具函数
│   ├── package.json                   # 项目依赖
│   └── vite.config.js                 # Vite配置
│
└── wyy-backend/                       # 原Python Flask后端(已废弃)
```

## 开发说明

### 后端配置修改

如需修改数据库连接或其他配置，编辑 `wyy-backend-spring/src/main/resources/application.yml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://your-host:3306/your-db?useSSL=false&serverTimezone=UTC
    username: your-username
    password: your-password
```

### 前端API配置

如需修改后端API地址，编辑 `wyy-frontend/src/api/index.js` 中的 `baseURL`：

```javascript
baseURL: 'http://your-backend-host:8080/api'
```

## 常见问题

### 数据库连接失败
- 确保MySQL服务正在运行
- 检查数据库连接配置是否正确
- 确认数据库已创建

### 前后端无法通信
- 确保后端运行在8080端口
- 检查前端API配置中的baseURL
- 查看浏览器控制台是否有CORS错误

### JWT认证失败
- 检查JWT secret配置是否一致
- 确认token格式正确 (Bearer token)
- 查看token是否过期

## 许可证

本项目仅用于学习和演示目的。
