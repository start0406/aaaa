<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>商品管理 - 校园二手交易平台后台</title>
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
        <h2>商品管理</h2>
        <div class="sub">
            共 <c:out value="${requestScope.goodsList.size()}"/> 条商品记录，按发布时间倒序排列　数据来源：MySQL goods 表
            <a class="btn primary" style="float:right;margin-top:-28px"
               href="${pageContext.request.contextPath}/goods_add.jsp">新增商品</a>
        </div>
        <table>
            <tr>
                <th style="width:52px">ID</th>
                <th>商品标题</th>
                <th style="width:90px">分类</th>
                <th style="width:90px">价格</th>
                <th style="width:90px">卖家</th>
                <th style="width:80px">状态</th>
                <th style="width:150px">审核说明</th>
                <th style="width:150px">发布时间</th>
                <th style="width:250px">操作</th>
            </tr>
            <c:forEach var="g" items="${requestScope.goodsList}">
            <tr>
                <td>${g.id}</td>
                <td><c:out value="${g.title}"/></td>
                <td><c:out value="${g.category}"/></td>
                <td class="price">￥<fmt:formatNumber value="${g.price}" pattern="0.00"/></td>
                <td><c:out value="${g.sellerName}"/></td>
                <td>
                    <c:choose>
                        <c:when test="${g.status == 0}"><span class="tag wait">待审核</span></c:when>
                        <c:when test="${g.status == 1}"><span class="tag pass">已通过</span></c:when>
                        <c:when test="${g.status == 2}"><span class="tag reject">已驳回</span></c:when>
                        <c:otherwise><span class="tag off">已下架</span></c:otherwise>
                    </c:choose>
                </td>
                <td><c:out value="${empty g.auditReason ? '-' : g.auditReason}"/></td>
                <td><c:out value="${g.createTime}"/></td>
                <td>
                    <a class="btn" href="${pageContext.request.contextPath}/goodsEdit?id=${g.id}">编辑</a>
                    <c:if test="${g.status == 0}">
                        <form action="${pageContext.request.contextPath}/goodsAudit" method="post" style="display:inline">
                            <input type="hidden" name="id" value="${g.id}">
                            <input type="hidden" name="action" value="pass">
                            <button class="btn primary" type="submit">通过</button>
                        </form>
                        <form action="${pageContext.request.contextPath}/goodsAudit" method="post" style="display:inline">
                            <input type="hidden" name="id" value="${g.id}">
                            <input type="hidden" name="action" value="reject">
                            <input type="hidden" name="reason" value="商品信息不符合平台规定">
                            <button class="btn danger" type="submit">驳回</button>
                        </form>
                    </c:if>
                    <a class="btn danger" href="${pageContext.request.contextPath}/goodsDelete?id=${g.id}" onclick="return confirm('确认删除该商品？')">删除</a>
                </td>
            </tr>
            </c:forEach>
        </table>
    </div>
</div>
</body>
</html>
