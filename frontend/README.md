# 驾校管理系统 - 前端

基于 Vue 3 + Element Plus 的驾校管理系统前端项目

## 技术栈

- **Vue 3.3.4** - 渐进式 JavaScript 框架
- **Vue Router 4.2.5** - 官方路由管理器
- **Pinia 2.1.7** - Vue 状态管理
- **Element Plus 2.4.4** - Vue 3 组件库
- **ECharts 5.4.3** - 数据可视化图表库
- **Axios 1.6.2** - HTTP 客户端

## 项目结构

```
frontend/
├── public/              # 静态资源
├── src/
│   ├── api/            # API 接口封装
│   │   ├── user.js
│   │   ├── student.js
│   │   ├── coach.js
│   │   ├── appointment.js
│   │   ├── exam.js
│   │   └── ...
│   ├── assets/         # 资源文件
│   ├── components/     # 公共组件
│   ├── layout/         # 布局组件
│   │   └── MainLayout.vue
│   ├── router/         # 路由配置
│   │   └── index.js
│   ├── store/          # 状态管理
│   │   ├── index.js
│   │   └── user.js
│   ├── styles/         # 样式文件
│   │   └── index.css
│   ├── utils/          # 工具函数
│   │   └── request.js
│   ├── views/          # 页面组件
│   │   ├── Login.vue
│   │   ├── Dashboard.vue
│   │   ├── student/
│   │   ├── coach/
│   │   ├── appointment/
│   │   └── ...
│   ├── App.vue
│   └── main.js
├── .eslintrc.js        # ESLint 配置
├── .gitignore
├── package.json
├── vue.config.js       # Vue CLI 配置
└── README.md
```

## 开发指南

### 安装依赖

```bash
npm install
```

### 启动开发服务器

```bash
npm run serve
```

访问: http://localhost:8081

### 构建生产版本

```bash
npm run build
```

### 代码检查

```bash
npm run lint
```

## 功能模块

### 1. 用户认证
- 登录/登出
- 用户信息管理
- Token 认证

### 2. 学员管理
- 学员列表查询
- 学员信息增删改查
- 学习状态管理

### 3. 教练管理
- 教练列表查询
- 教练信息管理
- 资质审核

### 4. 课程预约
- 预约列表
- 新增预约
- 预约确认/取消

### 5. 考勤管理
- 考勤记录查询
- 考勤签到/签退

### 6. 考试管理
- 考试列表
- 考试报名
- 成绩录入与查询

### 7. 基础数据
- 课程类型管理
- 训练场地管理
- 系统公告发布

### 8. 数据统计
- 学员统计图表
- 预约趋势分析
- 使用 ECharts 展示

## API 接口

所有 API 请求都会通过 `/api` 前缀代理到后端服务器 (http://localhost:8080)

### 请求封装

```javascript
import request from '@/utils/request'

export function getStudentList(params) {
  return request({
    url: '/student/list',
    method: 'get',
    params
  })
}
```

### 统一响应格式

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {}
}
```

## 样式规范

### 主题色

- 主色调: `#409eff` (蓝色)
- 成功色: `#67c23a`
- 警告色: `#e6a23c`
- 危险色: `#f56c6c`
- 信息色: `#909399`

### 布局

- 侧边栏宽度: 200px
- 顶部栏高度: 60px
- 内容区域: 自适应

## 路由配置

### 公开路由
- `/login` - 登录页

### 需要认证的路由
- `/dashboard` - 首页
- `/student` - 学员管理
- `/coach` - 教练管理
- `/appointment` - 课程预约
- `/exam` - 考试管理
- 等...

## 状态管理

使用 Pinia 进行状态管理：

```javascript
import { useUserStore } from '@/store/user'

const userStore = useUserStore()
userStore.setUserInfo(userInfo)
```

## 环境变量

开发环境默认配置：
- 后端API地址: http://localhost:8080
- 前端端口: 8081

## 浏览器支持

- Chrome (推荐)
- Firefox
- Safari
- Edge

## 注意事项

1. 确保后端服务已启动
2. 首次运行需要安装依赖
3. 开发模式支持热更新
4. 生产构建后需要部署到 Web 服务器

## 常见问题

### 1. 依赖安装失败
使用淘宝镜像:
```bash
npm config set registry https://registry.npmmirror.com
```

### 2. 端口被占用
修改 `vue.config.js` 中的端口配置

### 3. API 请求失败
- 检查后端服务是否启动
- 检查代理配置是否正确
- 查看浏览器控制台错误信息









