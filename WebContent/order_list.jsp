<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, com.campus.entity.Order" %>
<%
    List<Order> orderList = (List<Order>) request.getAttribute("orderList");
    if (orderList == null) { orderList = new java.util.ArrayList<Order>(); }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>订单管理 - 校园二手交易平台后台</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/style.css">
</head>
<body>
<div class="nav">
    <div class="brand">校园二手交易平台<span>campus_secondhand</span></div>
    <div class="menu">
        <a href="${pageContext.request.contextPath}/index.jsp">首页</a>
        <a href="${pageContext.request.contextPath}/goodsList">商品管理</a>
        <a class="on" href="${pageContext.request.contextPath}/orderList">订单管理</a>
        <a href="${pageContext.request.contextPath}/reportList">举报管理</a>
    </div>
    <div class="user">当前管理员：<b>${sessionScope.admin.realName}</b>
        &nbsp;|&nbsp;<a href="${pageContext.request.contextPath}/logout" style="color:#ffd7d7">退出</a></div>
</div>

<div class="wrap">
    <div class="card">
        <h2>订单管理</h2>
        <div class="sub">共 <%= orderList.size() %> 条订单　数据来源：MySQL 库中的 `order` 表（保留字需反引号）</div>
        <table>
            <tr>
                <th style="width:52px">ID</th>
                <th style="width:150px">订单编号</th>
                <th>商品</th>
                <th style="width:80px">买家</th>
                <th style="width:80px">卖家</th>
                <th style="width:90px">成交价</th>
                <th style="width:90px">状态</th>
                <th style="width:150px">下单时间</th>
            </tr>
            <% for (Order o : orderList) { %>
            <tr>
                <td><%= o.getId() %></td>
                <td><%= o.getOrderNo() %></td>
                <td><%= o.getGoodsTitle() %></td>
                <td><%= o.getBuyerName() %></td>
                <td><%= o.getSellerName() %></td>
                <td class="price">￥<%= String.format("%.2f", o.getPrice()) %></td>
                <td>
                    <% if (o.getStatus() == 0) { %><span class="tag wait">待确认</span>
                    <% } else if (o.getStatus() == 1) { %><span class="tag pass">已完成</span>
                    <% } else { %><span class="tag off">已取消</span><% } %>
                </td>
                <td><%= o.getCreateTime() %></td>
            </tr>
            <% } %>
        </table>
    </div>
</div>
</body>
</html>
