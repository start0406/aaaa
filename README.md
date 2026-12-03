# 校园二手交易平台后台（CampusSecondHand）

面向校园二手交易的**管理员后台**：卖家发布商品后进入待审核队列，管理员审核通过/驳回，
买家下单后产生订单记录，用户举报的违规商品由管理员核实并联动下架。

## 技术栈

- 语言/规范：Java 8，**JavaEE 8（`javax.servlet.*`）**
- Web 容器：**Tomcat 9**（不使用 Tomcat 10+，不引入 `jakarta.*`）
- 数据库：MySQL 8（JDBC + `PreparedStatement`，无 ORM）
- 视图：JSP + JSTL/EL + 少量脚本片段
- 构建：Maven（`war` 打包），也支持 JDK 手工编译打包
- 分层：`entity`—`dao`—`servlet`—`filter`—`util`

## 核心功能

| 模块 | 说明 | 主要类 |
| --- | --- | --- |
| 登录/退出 | 管理员账号校验，登录信息写入 `HttpSession` | `LoginServlet`、`LogoutServlet`、`AdminDao` |
| 登录拦截 | 未登录访问后台页面统一跳登录页，静态资源与 `/health` 放行 | `LoginFilter` |
| 商品管理 | 列表、新增（初始为待审核）、编辑、删除、审核通过/驳回 | `GoodsListServlet`、`GoodsAddServlet`、`GoodsEditServlet`、`GoodsDeleteServlet`、`GoodsAuditServlet`、`GoodsDao` |
| 订单管理 | 平台全部订单查询（订单号/商品/买卖双方/金额/状态） | `OrderListServlet`、`OrderDao` |
| 举报管理 | 举报列表，核实后联动把商品置为已下架，或驳回 | `ReportListServlet`、`ReportHandleServlet`、`ReportDao` |
| 健康检查 | 返回 JSON，用于部署后验证 Tomcat 与数据库 | `HealthServlet` |

## 数据库

- 库：`campus_secondhand`，建表与测试数据见 [`sql/init.sql`](sql/init.sql)
- 表：`admin`、`goods`、`order`、`report`
- `goods.status`：0 待审核、1 已通过、2 已驳回、3 已下架
- 注意：`order` 是 MySQL 保留字，SQL 中需写成 `` `order` ``

## 快速开始（本地）

```bash
mysql -u root -p --default-character-set=utf8mb4 < sql/init.sql
mvn clean package
# 把 target/CampusSecondHand.war 放进 Tomcat9 的 webapps，然后 startup
```

访问：`http://localhost:8080/CampusSecondHand/login.jsp`，测试账号 `admin / admin123`。

数据库连接在 `src/jdbc.properties` 中配置，也可用 `DB_URL` / `DB_USER` / `DB_PASSWORD` 环境变量覆盖。

## 部署文档

完整部署步骤、验证方式与故障分支见 **[DEPLOY.md](DEPLOY.md)**。

## 配对部署验证

本项目已由 ＿＿＿＿（搭档姓名） 在 ＿＿＿＿（环境：OS/JDK/Tomcat/MySQL 版本）中独立部署：
结果为 ＿＿（成功 / 部分成功 / 未成功），证据：＿＿＿（截图 / issue 链接 / 搭档仓库记录）。
（本节待搭档信息落实后填写。）

## 仓库

- 地址：<https://github.com/start0406/aaaa>
- 分支：`main`
