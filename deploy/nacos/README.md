# 在 Docker Desktop 上部署 Nacos

适配本项目（Spring Cloud Alibaba `2021.0.4.0` → Nacos Client 2.2.x），服务端镜像统一使用 `nacos/nacos-server:v2.2.3`。

提供两个方案：

| 方案 | 文件 | 适用 |
| --- | --- | --- |
| A. 单机 standalone（默认） | `docker-compose.yml` | 开发 / 调试，零配置启动 |
| B. 单机 + MySQL 持久化 | `docker-compose-mysql.yml` | 接近生产；数据存在 MySQL 中 |

> Docker Desktop 的 `localhost` 默认会被转发到容器的发布端口，因此本机的 Spring Boot 应用直接连 `127.0.0.1:8848` 即可，无需任何额外网络配置。

## 端口说明（Nacos 2.x 必须暴露）

| 端口 | 协议 | 用途 |
| --- | --- | --- |
| 8848 | HTTP | 控制台 / OpenAPI |
| 9848 | gRPC | 客户端连接（Nacos 2.x 必须） |
| 9849 | gRPC | 服务端集群（单机也建议保留） |

如果只暴露 8848，会出现"控制台能登，但客户端连不上 / 注册失败"的问题。

---

## 方案 A：单机 standalone（推荐开发）

### 启动

在 PowerShell 中：

```powershell
cd f:\weavingFunWorkshop\deploy\nacos
docker compose up -d
```

### 等待健康检查通过

```powershell
docker compose ps
# STATUS 列出现 (healthy) 即可
```

也可以直接看日志：

```powershell
docker compose logs -f nacos
```

### 访问控制台

浏览器打开：<http://localhost:8848/nacos>

默认账号 / 密码：`nacos / nacos`

### 停止 / 卸载

```powershell
docker compose down            # 仅停止容器（保留数据卷）
docker compose down -v         # 同时删除数据卷（重置）
```

---

## 方案 B：带 MySQL 持久化

### 1. 拉取 Nacos 官方 MySQL 建表 SQL

```powershell
cd f:\weavingFunWorkshop\deploy\nacos
powershell -ExecutionPolicy Bypass -File .\fetch-mysql-schema.ps1
```

执行后会得到：`deploy/nacos/mysql/init/nacos-mysql.sql`，MySQL 容器首次启动时会自动加载。

### 2. 启动

```powershell
docker compose -f docker-compose-mysql.yml up -d
```

> MySQL 容器对外端口是 **3307**（避免和你本机已有的 3306 冲突），数据库 `nacos`，账号 `nacos / nacos123`。

### 3. 验证

```powershell
docker compose -f docker-compose-mysql.yml ps
docker compose -f docker-compose-mysql.yml logs -f nacos
```

控制台同样在 <http://localhost:8848/nacos>。

### 4. 停止 / 卸载

```powershell
docker compose -f docker-compose-mysql.yml down
docker compose -f docker-compose-mysql.yml down -v   # 连数据库一起清掉
```

---

## 与本项目对接

各微服务的 `application.yml` 已经配置好：

```yaml
spring:
  cloud:
    nacos:
      discovery:
        server-addr: 127.0.0.1:8848
```

如果你**开启了 Nacos 鉴权**（本仓库的两个 compose 文件均默认开启），需要在每个微服务的 `application.yml` 里追加：

```yaml
spring:
  cloud:
    nacos:
      discovery:
        username: nacos
        password: nacos
```

否则会看到 `403 user not found` 之类的错误。

如果不想加，可以把 compose 文件里的 `NACOS_AUTH_ENABLE: "true"` 改成 `"false"` 后重启。

---

## 常见问题

1. **客户端报 `failed to req API:/nacos/v1/ns/instance ... connect timed out`**
   多半是没暴露 9848 端口。检查 `docker compose ps`，确认 `0.0.0.0:9848->9848/tcp`。

2. **WSL2 内存暴涨 / 启动缓慢**
   compose 已经把 JVM 限制到 `-Xms512m -Xmx512m`，开发够用。需要更多可调高 `JVM_XMS` / `JVM_XMX`。

3. **容器内时区不对**
   方案 B 的 MySQL 已经设了 `TZ=Asia/Shanghai`；Nacos 容器如有需要可加 `TZ: Asia/Shanghai` 环境变量。

4. **重置全部数据**
   ```powershell
   docker compose down -v
   docker compose -f docker-compose-mysql.yml down -v
   ```

5. **Linux/macOS 用户**
   把命令里的 `powershell -ExecutionPolicy Bypass -File ...` 替换为：
   ```bash
   curl -o mysql/init/nacos-mysql.sql \
     https://raw.githubusercontent.com/alibaba/nacos/2.2.3/distribution/conf/mysql-schema.sql
   ```
   其余 `docker compose` 命令完全一致。
