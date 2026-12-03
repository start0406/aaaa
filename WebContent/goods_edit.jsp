<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.campus.entity.Goods" %>
<%
    Goods goods = (Goods) request.getAttribute("goods");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>编辑商品 - 校园二手交易平台后台</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/style.css">
</head>
<body>
<div class="nav">
    <div class="brand">校园二手交易平台<span>campus_secondhand</span></div>
    <div class="menu">
        <a href="${pageContext.request.contextPath}/index.jsp">首页</a>
        <a class="on" href="${pageContext.request.contextPath}/goodsList">商品管理</a>
        <a href="${pageContext.request.contextPath}/orderList">订单管理</a>
        <a href="${pageContext.request.contextPath}/reportList">举报管理</a>
    </div>
    <div class="user">当前管理员：<b>${sessionScope.admin.realName}</b>
        &nbsp;|&nbsp;<a href="${pageContext.request.contextPath}/logout" style="color:#ffd7d7">退出</a></div>
</div>

<div class="wrap">
    <div class="card">
        <h2>编辑商品信息</h2>
        <div class="sub">商品 ID：<%= goods == null ? "" : goods.getId() %>　（GoodsEditServlet：GET 回显，POST 保存）</div>
        <form action="${pageContext.request.contextPath}/goodsEdit" method="post">
            <input type="hidden" name="id" value="<%= goods == null ? 0 : goods.getId() %>">
            <div class="form-row">
                <label>商品标题</label>
                <input type="text" name="title" value="<%= goods == null ? "" : goods.getTitle() %>">
            </div>
            <div class="form-row">
                <label>分类</label>
                <select name="category">
                    <%
                        String cat = goods == null || goods.getCategory() == null ? "" : goods.getCategory();
                        String[] cats = {"教材", "数码", "生活", "运动", "其他"};
                        for (String c : cats) {
                    %>
                    <option value="<%= c %>" <%= c.equals(cat) ? "selected" : "" %>><%= c %></option>
                    <% } %>
                </select>
            </div>
            <div class="form-row">
                <label>价格（元）</label>
                <input type="text" name="price" value="<%= goods == null ? "" : String.format("%.2f", goods.getPrice()) %>">
            </div>
            <div class="form-row">
                <label>商品描述</label>
                <textarea name="description"><%= goods == null || goods.getDescription() == null ? "" : goods.getDescription() %></textarea>
            </div>
            <div class="form-row">
                <label>图片文件名<span class="hint">上传至 /static 目录，如 book.jpg</span></label>
                <input type="text" name="image" value="<%= goods == null || goods.getImage() == null ? "" : goods.getImage() %>">
            </div>
            <div class="form-row">
                <button class="btn primary" type="submit">保存修改</button>
                <a class="btn" href="${pageContext.request.contextPath}/goodsList">返回列表</a>
            </div>
        </form>
    </div>
</div>
</body>
</html>
