# Spring Cloud Alibaba 微服务项目

基于 Spring Cloud Alibaba 的微服务项目，包含 `auth`、`gateway`、`product`、`order` 等核心服务模块，支持统一认证、网关路由、商品管理、订单处理等业务能力。

## 项目结构

- `auth`：认证中心，负责登录、鉴权、Token 签发与刷新
- `gateway`：网关服务，负责统一入口、路由转发、权限校验、限流等
- `product`：商品服务，负责商品信息、库存、上下架等功能
- `order`：订单服务，负责订单创建、查询、取消、状态流转等功能

## 技术栈

- Spring Boot
- Spring Cloud Alibaba
- Nacos
- OpenFeign
- Gateway
- MySQL
- MyBatis / MyBatis-Plus

## 环境要求

- JDK 8+ / JDK 17
- Maven 3.6+
- MySQL 5.7+
- Nacos 2.x

## 功能特性

- 统一登录认证
- 网关统一访问入口
- 服务注册与发现
- 配置中心统一管理
- 服务间远程调用
- 商品与订单分布式服务拆分
- 支持接口权限控制

## 快速开始

### 1. 克隆项目

```bash
git clone https://github.com/encz83/weavingFunWorkshop.git
cd your-project
