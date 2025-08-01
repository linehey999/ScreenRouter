

# 数据大屏远程配置系统

## 功能特性
- 大屏显示远程配置
- 页面切换实时同步
- 支持多种显示模式设置
- 可配置自动切换时间间隔
- WebSocket 实时通信支持
- 提供 HTTP API 和 WebSocket API 双接口支持

## 技术栈
- **后端**: Java + Spring Boot + WebSocket
- **前端**: Vue + Vite + WebSocket

## 快速开始
1. **启动后端服务**
   ```bash
   cd Java
   ./start.sh
   ```

2. **启动前端服务**
   ```bash
   cd Vue
   npm install
   npm run dev
   ```

3. **访问系统**
   打开浏览器访问 `http://localhost:8080` 进入系统

## 使用说明

### 控制面板功能
- 查看和修改当前配置
- 切换显示模式
- 设置自动切换时间间隔
- 手动切换显示页面

### 大屏显示功能
- 实时显示当前配置状态
- 自动或手动切换页面
- 支持多种页面展示模式

### 路由大屏功能
- 通过 WebSocket 进行前后端通信
- 支持远程控制大屏状态
- 实时推送配置更新

## API 接口

### HTTP 接口
- `GET /api/screen/config` - 获取当前配置
- `POST /api/screen/config` - 更新大屏配置
- `POST /api/screen/switch/{pageName}` - 切换显示页面
- `POST /api/screen/mode/{mode}` - 设置显示模式
- `POST /api/screen/interval/{interval}` - 设置页面切换时间间隔

### WebSocket 接口
- 订阅 `/topic/screen-switch` - 监听页面切换事件
- 订阅 `/topic/screen-config` - 获取配置更新通知
- 发送 `/app/switch-page` - 触发远程页面切换
- 发送 `/app/update-config` - 远程更新配置

## 项目结构

### 后端 (Java)
- `ScreenRouterApplication.java` - Spring Boot 启动类
- `WebSocketConfig.java` - WebSocket 配置
- `ScreenController.java` - API 接口定义
- `ScreenConfig.java` - 屏幕配置模型
- `WebSocketMessage.java` - WebSocket 消息模型
- `ScreenService.java` - 核心业务逻辑

### 前端 (Vue)
- `App.vue` - 主应用组件
- `main.js` - Vue 应用入口
- `router/index.js` - 路由配置
- `stores/screenStore.js` - 状态管理
- `websocket.js` - WebSocket 通信封装
- `ControlPanel.vue` - 控制面板界面
- `ScreenDisplay.vue` - 屏幕显示组件
- `ScreenRouter.vue` - 路由管理组件
- 页面组件存放在 `views/screen/` 目录下

## 开发说明

### 后端开发
使用 Spring Boot 框架开发，主要处理 WebSocket 通信和配置管理

### 前端开发
使用 Vue 3 + Vite 构建，通过 WebSocket 与后端实时通信

## 部署说明

### 后端部署
- 确保已安装 Java 环境
- 运行 `start.bat` (Windows) 或 `start.sh` (Linux/Mac)

### 前端部署
- 构建项目生成 dist 目录
- 将 dist 目录部署到 Web 服务器

## 注意事项
- 确保前后端服务正常通信
- WebSocket 需要服务器支持
- 修改配置时需注意数据格式一致性

## 扩展功能
可通过添加新的页面组件和配置项扩展系统功能
支持自定义显示模式和页面切换逻辑