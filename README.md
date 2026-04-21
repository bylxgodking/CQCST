# CQCST 管理系统

基于 [若依（RuoYi）](http://www.ruoyi.vip) 框架的前后端分离管理系统，采用 Spring Boot 3 + Vue 3 技术栈。

## 技术架构

| 层级 | 技术 | 版本 |
|------|------|------|
| 后端框架 | Spring Boot 3 | 3.9.1 |
| 持久层 | MyBatis | 3.0.5 |
| 数据库连接池 | Druid | 1.2.27 |
| Java 版本 | JDK | 17+ |
| 前端框架 | Vue | 3.5 |
| UI 组件库 | Element Plus | 2.13 |
| 构建工具 | Vite | 6.4 |
| 状态管理 | Pinia | 3.0 |

## 项目结构

```
CQCST/
├── RuoYi-Vue-springboot3/     # 后端工程（Spring Boot 3）
│   ├── ruoyi-admin/           # 启动模块 & 通用接口
│   ├── ruoyi-common/          # 公共工具模块
│   ├── ruoyi-cqcst/           # CQCST 业务模块
│   ├── ruoyi-framework/       # 框架核心模块
│   ├── ruoyi-generator/       # 代码生成模块
│   ├── ruoyi-quartz/          # 定时任务模块
│   ├── ruoyi-system/          # 系统管理模块
│   └── sql/                   # 数据库脚本
├── RuoYi-Vue3-master/         # 前端工程（Vue 3）
│   ├── src/                   # 源码目录
│   ├── public/                # 静态资源
│   └── vite/                  # Vite 配置
└── docs/                      # 项目文档
```

## 快速开始

### 环境要求

- JDK 17+
- Maven 3.6+
- Node.js 18+
- MySQL 8.0+

### 后端启动

```bash
cd RuoYi-Vue-springboot3

# 导入 sql/ 目录下的数据库脚本
# 修改 ruoyi-admin/src/main/resources/application-druid.yml 中的数据库连接配置

mvn clean install
mvn spring-boot:run -pl ruoyi-admin
```

### 前端启动

```bash
cd RuoYi-Vue3-master

npm install
npm run dev
```

## 许可证

[MIT License](LICENSE)
