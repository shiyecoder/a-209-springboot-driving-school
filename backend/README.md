# 驾校管理系统 - 后端

基于 Spring Boot + MyBatis 的驾校管理系统后端项目

## 技术栈

- **Spring Boot 2.7.14** - 基础框架
- **MyBatis** - ORM 框架
- **MySQL 8.0** - 数据库
- **Druid** - 数据库连接池
- **JWT** - 用户认证
- **Lombok** - 简化代码

## 项目结构

```
backend/
├── src/main/
│   ├── java/com/drivingschool/
│   │   ├── common/              # 公共类
│   │   │   ├── Result.java
│   │   │   └── PageResult.java
│   │   ├── config/              # 配置类
│   │   │   ├── CorsConfig.java
│   │   │   ├── MybatisConfig.java
│   │   │   └── WebConfig.java
│   │   ├── controller/          # 控制器层
│   │   │   ├── UserController.java
│   │   │   ├── StudentController.java
│   │   │   └── ...
│   │   ├── entity/              # 实体类
│   │   │   ├── User.java
│   │   │   ├── Student.java
│   │   │   └── ...
│   │   ├── exception/           # 异常处理
│   │   │   └── GlobalExceptionHandler.java
│   │   ├── interceptor/         # 拦截器
│   │   │   └── JwtInterceptor.java
│   │   ├── mapper/              # Mapper 接口
│   │   │   ├── UserMapper.java
│   │   │   └── ...
│   │   ├── service/             # 服务接口
│   │   │   ├── UserService.java
│   │   │   └── impl/
│   │   └── utils/               # 工具类
│   │       └── JwtUtil.java
│   └── resources/
│       ├── mapper/              # MyBatis XML
│       │   ├── UserMapper.xml
│       │   └── ...
│       ├── application.yml      # 主配置文件
│       ├── application-dev.yml  # 开发环境
│       ├── application-prod.yml # 生产环境
│       └── logback-spring.xml   # 日志配置
├── pom.xml                      # Maven 配置
└── README.md
```

## 数据库设计

### 核心表

- `users` - 用户表
- `roles` - 角色表
- `students` - 学员表
- `coaches` - 教练表
- `course_types` - 课程类型表
- `training_fields` - 训练场地表
- `appointments` - 预约表
- `attendance` - 考勤表
- `exams` - 考试表
- `exam_registrations` - 考试报名表
- `exam_scores` - 考试成绩表
- `notices` - 公告表
- `messages` - 消息表
- `student_progress` - 学员进度表
- `coach_schedules` - 教练课程安排表

## API 接口

### 基础路径

所有接口的基础路径为: `/api`

### 统一响应格式

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {}
}
```

### 用户模块 `/user`

- `POST /login` - 用户登录
- `POST /register` - 用户注册
- `GET /info/{userId}` - 获取用户信息
- `GET /list` - 用户列表
- `PUT /update` - 更新用户
- `DELETE /delete/{userId}` - 删除用户

### 学员模块 `/student`

- `GET /list` - 学员列表
- `GET /{studentId}` - 获取学员详情
- `POST /add` - 添加学员
- `PUT /update` - 更新学员
- `DELETE /delete/{studentId}` - 删除学员
- `PUT /status/{studentId}` - 更新学习状态

### 教练模块 `/coach`

- `GET /list` - 教练列表
- `GET /{coachId}` - 获取教练详情
- `POST /add` - 添加教练
- `PUT /update` - 更新教练
- `DELETE /delete/{coachId}` - 删除教练
- `PUT /certification/{coachId}` - 资质审核

### 预约模块 `/appointment`

- `GET /list` - 预约列表
- `GET /{appointmentId}` - 预约详情
- `POST /add` - 新增预约
- `PUT /update` - 更新预约
- `PUT /cancel/{appointmentId}` - 取消预约
- `PUT /confirm/{appointmentId}` - 确认预约

### 考试模块 `/exam`

- `GET /list` - 考试列表
- `POST /add` - 新增考试
- `POST /register` - 考试报名
- `POST /score/add` - 成绩录入
- `GET /scores/student/{studentId}` - 学员成绩

## 配置说明

### 数据库配置

编辑 `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/driving_school_db
    username: root
    password: 123456
```

### JWT 配置

```yaml
jwt:
  secret: drivingSchoolSecretKey2023
  expiration: 86400000  # 24小时
```

## 开发指南

### 环境要求

- JDK 1.8+
- Maven 3.6+
- MySQL 8.0+

### 启动步骤

1. 创建数据库并导入数据:
```bash
mysql -u root -p < driving_school_db.sql
```

2. 修改数据库配置 (如需要)

3. 启动项目:
```bash
mvn spring-boot:run
```

或在 IDE 中运行 `DrivingSchoolApplication.java`

### Maven 命令

```bash
# 清理
mvn clean

# 编译
mvn compile

# 打包
mvn package

# 跳过测试打包
mvn package -DskipTests
```

## 日志配置

日志文件位置: `logs/driving-school.log`

日志级别:
- 开发环境: INFO
- 生产环境: WARN

## 安全配置

### 密码加密

使用 MD5 加密存储用户密码

### JWT 认证

- 登录成功后返回 Token
- 请求头携带: `Authorization: Bearer {token}`
- Token 有效期: 24小时

### CORS 配置

已配置跨域支持，允许前端访问

## 异常处理

全局异常处理器 `GlobalExceptionHandler`:
- 运行时异常
- 业务异常
- 系统异常

## 性能优化

- Druid 连接池配置
- MyBatis 二级缓存
- 分页查询支持

## 部署说明

### 打包

```bash
mvn clean package -DskipTests
```

生成文件: `target/driving-school-backend-1.0.0.jar`

### 运行

```bash
java -jar target/driving-school-backend-1.0.0.jar
```

### 指定环境

```bash
# 开发环境
java -jar -Dspring.profiles.active=dev target/driving-school-backend-1.0.0.jar

# 生产环境
java -jar -Dspring.profiles.active=prod target/driving-school-backend-1.0.0.jar
```

## 测试

### 单元测试

```bash
mvn test
```

### 接口测试

推荐使用 Postman 或 ApiFox 进行接口测试

## 注意事项

1. 确保 MySQL 服务已启动
2. 数据库名称必须为 `driving_school_db`
3. 端口 8080 未被占用
4. 首次启动需要导入数据库脚本

## 常见问题

### 1. 数据库连接失败
- 检查 MySQL 是否启动
- 验证用户名密码
- 确认数据库是否存在

### 2. 端口被占用
修改 `application.yml` 中的 `server.port`

### 3. MyBatis 映射问题
- 检查 Mapper XML 路径
- 验证 namespace 是否正确
- 确认实体类字段映射

## License

MIT License









