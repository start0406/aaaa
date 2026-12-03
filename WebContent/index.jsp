<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.campus.dao.GoodsDao, com.campus.dao.OrderDao, com.campus.dao.ReportDao" %>
<%
    int goodsTotal = new GoodsDao().countAll();
    int waitAudit  = new GoodsDao().countByStatus(0);
    int passed     = new GoodsDao().countByStatus(1);
    int orderTotal = new OrderDao().countAll();
    int reportWait = new ReportDao().countByStatus(0);
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>后台首页 - 校园二手交易平台</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/style.css">
</head>
<body>
<div class="nav">
    <div class="brand">校园二手交易平台<span>campus_secondhand</span></div>
    <div class="menu">
        <a class="on" href="${pageContext.request.contextPath}/index.jsp">首页</a>
        <a href="${pageContext.request.contextPath}/goodsList">商品管理</a>
        <a href="${pageContext.request.contextPath}/orderList">订单管理</a>
        <a href="${pageContext.request.contextPath}/reportList">举报管理</a>
    </div>
    <div class="user">当前管理员：<b>${sessionScope.admin.realName}</b>（${sessionScope.admin.username}）
        &nbsp;|&nbsp;<a href="${pageContext.request.contextPath}/logout" style="color:#ffd7d7">退出</a></div>
</div>

<div class="wrap">
    <div class="stat">
        <div class="item"><div class="n"><%= goodsTotal %></div><div class="t">商品总数</div></div>
        <div class="item"><div class="n"><%= waitAudit %></div><div class="t">待审核商品</div></div>
        <div class="item"><div class="n"><%= passed %></div><div class="t">已通过商品</div></div>
        <div class="item"><div class="n"><%= orderTotal %></div><div class="t">订单总数</div></div>
        <div class="item"><div class="n"><%= reportWait %></div><div class="t">待处理举报</div></div>
    </div>

    <div class="card">
        <h2>后台功能说明</h2>
        <div class="sub">数据来源：MySQL campus_secondhand 库，DAO 层通过 JDBC 访问</div>
        <table>
            <tr><th style="width:180px">功能模块</th><th>说明</th></tr>
            <tr><td>商品管理</td><td>商品列表、审核通过与驳回、编辑、删除，对应 GoodsListServlet / GoodsAuditServlet / GoodsEditServlet / GoodsDeleteServlet</td></tr>
            <tr><td>订单管理</td><td>查看平台全部订单（订单号、商品、买卖双方、金额、状态），对应 OrderListServlet</td></tr>
            <tr><td>举报管理</td><td>核实举报并联动下架商品，或驳回举报，对应 ReportListServlet / ReportHandleServlet</td></tr>
            <tr><td>登录拦截</td><td>LoginFilter 拦截未登录请求，统一跳转登录页</td></tr>
        </table>
    </div>
</div>
</body>
</html>
