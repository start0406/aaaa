<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>新增商品 - 校园二手交易平台后台</title>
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
        <h2>新增商品</h2>
        <div class="sub">提交后写入 goods 表，初始状态为 0（待审核），再由管理员在列表中审核</div>
        <form action="${pageContext.request.contextPath}/goodsAdd" method="post">
            <div class="form-row">
                <label>商品标题<span class="hint">不能为空，最长 120 字符</span></label>
                <input type="text" name="title" placeholder="例如：计算机网络 第七版 教材">
            </div>
            <div class="form-row">
                <label>分类</label>
                <select name="category">
                    <option>教材</option>
                    <option>数码</option>
                    <option>生活</option>
                    <option>运动</option>
                    <option>其他</option>
                </select>
            </div>
            <div class="form-row">
                <label>价格（元）<span class="hint">必须为数字，最多两位小数</span></label>
                <input type="text" name="price" placeholder="例如：39.90">
            </div>
            <div class="form-row">
                <label>商品描述</label>
                <textarea name="description" placeholder="成色、购买时间、配件情况等"></textarea>
            </div>
            <div class="form-row">
                <label>图片文件名<span class="hint">上传到 /static 目录，如 book.jpg</span></label>
                <input type="text" name="image" placeholder="book.jpg">
            </div>
            <div class="form-row">
                <label>卖家 ID / 卖家姓名</label>
                <input type="text" name="sellerId" value="1001" style="max-width:180px;display:inline-block">
                <input type="text" name="sellerName" value="李正龙" style="max-width:180px;display:inline-block;margin-left:10px">
            </div>
            <div class="form-row">
                <button class="btn primary" type="submit">提交（待审核）</button>
                <a class="btn" href="${pageContext.request.contextPath}/goodsList">返回列表</a>
            </div>
        </form>
    </div>
</div>
</body>
</html>
