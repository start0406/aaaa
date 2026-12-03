<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>管理员登录 - 校园二手交易平台后台</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/style.css">
</head>
<body>
<div class="login-box">
    <h1>校园二手交易平台后台</h1>
    <div class="sub">管理员登录后才能进入商品审核、订单与举报管理</div>
    <% if (request.getAttribute("error") != null) { %>
    <div class="err"><%= request.getAttribute("error") %></div>
    <% } %>
    <form action="${pageContext.request.contextPath}/login" method="post">
        <div class="form-row">
            <label>管理员账号</label>
            <input type="text" name="username" value="admin" placeholder="请输入管理员账号">
        </div>
        <div class="form-row">
            <label>登录密码</label>
            <input type="password" name="password" placeholder="请输入登录密码">
        </div>
        <button type="submit">登 录</button>
    </form>
    <div class="tip">测试账号 admin / admin123</div>
</div>
</body>
</html>
