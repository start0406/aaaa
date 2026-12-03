# 校园二手交易平台后台 部署文档（DEPLOY.md）

本文档的目标是：**一个没有参与开发的人，拿到仓库后可以照着做完部署并访问成功**。
技术栈固定为 JavaEE8（`javax.*`）+ Tomcat 9 + JDK 8/11 + MySQL 8，不使用 Tomcat 10+、不出现 `jakarta.*`。

## 一、环境前提

| 组件 | 版本要求 | 说明 |
| --- | --- | --- |
| JDK | 8 或 11 | `java -version` 能正常输出 |
| Tomcat | 9.0.x | 必须是 9，10+ 使用 `jakarta.*`，本项目的 Servlet 将无法加载 |
| MySQL | 8.0+ | 默认端口 3306，字符集 utf8mb4 |
| Maven | 3.8+（可选） | 用 `mvn clean package` 构建；不装 Maven 也可用 JDK 手工编译打包 |

## 二、目录结构

```
aaaa/
├── pom.xml                     # 打包 war，warSourceDirectory=WebContent
├── src/
│   ├── jdbc.properties         # 数据库配置模板（可被环境变量覆盖）
│   └── com/campus/
│       ├── entity/             # Admin / Goods / Order / Report
│       ├── dao/                # AdminDao / GoodsDao / OrderDao / ReportDao
│       ├── servlet/            # 10 个 Servlet（登录、商品、订单、举报、健康检查）
│       ├── filter/             # LoginFilter 登录拦截
│       └── util/               # DBUtil 读取配置、获取连接、关闭资源
├── WebContent/
│   ├── WEB-INF/web.xml         # servlet / filter 映射
│   ├── login.jsp  index.jsp  goods_list.jsp  goods_add.jsp
│   ├── goods_edit.jsp  order_list.jsp  report_list.jsp
│   └── static/style.css
└── sql/init.sql                # 建库建表 + 测试数据
```

> 说明：仓库中 `src` 为源码目录（非标准 Maven `src/main/java` 布局），`pom.xml` 已通过
> `sourceDirectory` 与 `warSourceDirectory` 显式指定，因此 `mvn package` 也能正常打包。

## 三、数据库初始化

```bash
mysql -u root -p --default-character-set=utf8mb4 < sql/init.sql
```

脚本会创建库 `campus_secondhand`、四张表（`admin`、`goods`、`order`、`report`）并写入测试数据。
其中订单表名是 MySQL 保留字，建表与查询都要写成 `` `order` ``（加反引号）。

验证：

```bash
mysql -u root -p -e "use campus_secondhand; show tables;"
```

## 四、数据库配置

修改 `src/jdbc.properties`（或部署后修改 `WEB-INF/classes/jdbc.properties`）：

```properties
db.driver=com.mysql.cj.jdbc.Driver
db.url=jdbc:mysql://localhost:3306/campus_secondhand?useUnicode=true&characterEncoding=UTF-8&useSSL=false&serverTimezone=Asia/Shanghai
db.user=root
db.password=root
```

也可以不改文件，直接用环境变量覆盖（优先级更高）：`DB_URL`、`DB_USER`、`DB_PASSWORD`。
优先级顺序为：系统属性 > 环境变量 > jdbc.properties > 代码默认值。

## 五、构建

方式一（Maven）：

```bash
mvn clean package
# 产物：target/CampusSecondHand.war
```

方式二（无 Maven 时手工编译，Windows PowerShell 示例）：

```powershell
$jdk="C:\Program Files\Java\jdk-11\bin"
$tc="D:\apache-tomcat-9.0.98"
$stage="build\campus"
New-Item -ItemType Directory -Force -Path "$stage\WEB-INF\classes","$stage\WEB-INF\lib" | Out-Null
Copy-Item -Path "WebContent\*" -Destination $stage -Recurse -Force
& "$jdk\javac.exe" -encoding UTF-8 --release 8 -cp "$tc\lib\servlet-api.jar" -d "$stage\WEB-INF\classes" (Get-ChildItem -Recurse src -Filter *.java)
Copy-Item "src\jdbc.properties" "$stage\WEB-INF\classes\jdbc.properties"
# 依赖 jar：mysql-connector-j-8.0.33.jar、jstl-1.2.jar 放入 WEB-INF\lib
& "$jdk\jar.exe" -cf "build\CampusSecondHand.war" -C $stage .
```

## 六、部署与启动

1. 把 `CampusSecondHand.war` 放进 Tomcat 的 `webapps` 目录；
2. 启动 Tomcat：
   - Windows：`bin\startup.bat`
   - Linux/macOS：`bin/startup.sh`
3. 等待日志出现 `Server startup in xxx ms`，此时上下文路径为 `/CampusSecondHand`。

## 七、验证访问

| 检查项 | 地址 | 期望结果 |
| --- | --- | --- |
| 登录页 | `http://localhost:8080/CampusSecondHand/login.jsp` | 显示管理员登录表单 |
| 健康检查 | `http://localhost:8080/CampusSecondHand/health` | 返回 `{"status":"UP","db":true,"goods":8}` |
| 后台首页 | 登录后跳转 `index.jsp` | 显示商品/订单/举报统计 |

测试账号：`admin / admin123`（另有 `lizl / 123456`）。

## 八、常见问题（故障分支）

| 现象 | 原因 | 处理 |
| --- | --- | --- |
| 启动报 `java.lang.ClassNotFoundException: javax.servlet.http.HttpServlet` | 用了 Tomcat 10+（`jakarta.*`） | 换回 Tomcat 9，不要升级 JDK 到 17+ 的 Tomcat10 |
| 页面 500，异常 `Unknown database 'campus_secondhand'` | 未执行 `sql/init.sql` | 重新导入初始化脚本 |
| 页面 500，异常 `Access denied for user 'root'@'localhost'` | `jdbc.properties` 密码与本机 MySQL 不一致 | 改配置或用 `DB_PASSWORD` 环境变量覆盖 |
| 启动报 `Port 8080 required by ... is already in use` | 8080 端口被占用 | 改 `conf/server.xml` 的 Connector 端口，或先停掉占用进程 |
| WAR 放进 webapps 后仍访问 404 | 上下文路径写错，或 WAR 未解压 | 访问路径应为 `/CampusSecondHand/...`；检查 `logs/catalina.out` |
| JSP 报 `org.apache.jasper.JasperException` | 缺 `jstl-1.2.jar`（页面使用了 `<c:forEach>`） | 把 jstl 放进 `WEB-INF/lib` |
| 列表中文乱码 | 连接串缺 `characterEncoding=UTF-8` | 保持 `db.url` 中的 `useUnicode=true&characterEncoding=UTF-8` |
| 访问任意后台页被跳回登录页 | `LoginFilter` 正常拦截 | 先登录，再访问；`/health` 与静态资源已放行 |

## 九、非 IDE 验证记录

部署完成后，不通过 IDE，直接用浏览器访问上述地址；并用 `curl` 复核：

```bash
curl -i http://localhost:8080/CampusSecondHand/health
curl -i http://localhost:8080/CampusSecondHand/goodsList   # 未登录应返回 302 到 login.jsp
```
