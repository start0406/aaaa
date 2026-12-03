<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, com.campus.entity.Report" %>
<%
    List<Report> reportList = (List<Report>) request.getAttribute("reportList");
    if (reportList == null) { reportList = new java.util.ArrayList<Report>(); }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>举报管理 - 校园二手交易平台后台</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/style.css">
</head>
<body>
<div class="nav">
    <div class="brand">校园二手交易平台<span>campus_secondhand</span></div>
    <div class="menu">
        <a href="${pageContext.request.contextPath}/index.jsp">首页</a>
        <a href="${pageContext.request.contextPath}/goodsList">商品管理</a>
        <a href="${pageContext.request.contextPath}/orderList">订单管理</a>
        <a class="on" href="${pageContext.request.contextPath}/reportList">举报管理</a>
    </div>
    <div class="user">当前管理员：<b>${sessionScope.admin.realName}</b>
        &nbsp;|&nbsp;<a href="${pageContext.request.contextPath}/logout" style="color:#ffd7d7">退出</a></div>
</div>

<div class="wrap">
    <div class="card">
        <h2>举报管理</h2>
        <div class="sub">共 <%= reportList.size() %> 条举报记录　核实举报将联动把对应商品置为“已下架”</div>
        <table>
            <tr>
                <th style="width:52px">ID</th>
                <th>被举报商品</th>
                <th style="width:80px">举报人</th>
                <th style="width:100px">举报理由</th>
                <th>详细说明</th>
                <th style="width:80px">状态</th>
                <th style="width:170px">处理结果</th>
                <th style="width:150px">举报时间</th>
                <th style="width:210px">操作</th>
            </tr>
            <% for (Report r : reportList) { %>
            <tr>
                <td><%= r.getId() %></td>
                <td><%= r.getGoodsTitle() %></td>
                <td><%= r.getReporterName() %></td>
                <td><%= r.getReason() == null ? "" : r.getReason() %></td>
                <td><%= r.getDetail() == null ? "" : r.getDetail() %></td>
                <td>
                    <% if (r.getStatus() == 0) { %><span class="tag wait">待处理</span>
                    <% } else if (r.getStatus() == 1) { %><span class="tag pass">已核实</span>
                    <% } else { %><span class="tag reject">已驳回</span><% } %>
                </td>
                <td><%= r.getHandleResult() == null ? "-" : r.getHandleResult() %></td>
                <td><%= r.getCreateTime() %></td>
                <td>
                    <% if (r.getStatus() == 0) { %>
                    <form action="${pageContext.request.contextPath}/reportHandle" method="post" style="display:inline">
                        <input type="hidden" name="id" value="<%= r.getId() %>">
                        <input type="hidden" name="goodsId" value="<%= r.getGoodsId() %>">
                        <input type="hidden" name="action" value="confirm">
                        <input type="hidden" name="result" value="举报属实，已下架该商品">
                        <button class="btn primary" type="submit">核实并下架</button>
                    </form>
                    <form action="${pageContext.request.contextPath}/reportHandle" method="post" style="display:inline">
                        <input type="hidden" name="id" value="<%= r.getId() %>">
                        <input type="hidden" name="goodsId" value="<%= r.getGoodsId() %>">
                        <input type="hidden" name="action" value="reject">
                        <input type="hidden" name="result" value="举报不成立，已驳回">
                        <button class="btn danger" type="submit">驳回</button>
                    </form>
                    <% } else { %>-<% } %>
                </td>
            </tr>
            <% } %>
        </table>
    </div>
</div>
</body>
</html>
