package com.campus.servlet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

// 实验一：Servlet 生命周期与请求响应模型的最小验证
// 映射关系写在 web.xml（/hello），不使用注解，便于与项目其他 Servlet 保持一致
public class HelloServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // 容器创建实例时调用一次
    @Override
    public void init() throws ServletException {
        System.out.println("[HelloServlet] init()  —— 实例被容器创建，时间 " + now());
    }

    // 每次请求都会先进入 service()，再由它分发到 doGet/doPost
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        System.out.println("[HelloServlet] service() —— 收到 " + req.getMethod() + " 请求，URI=" + req.getRequestURI());
        super.service(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // 1. 必须在写出内容之前设置编码，否则中文乱码
        resp.setContentType("text/html;charset=UTF-8");
        resp.setCharacterEncoding("UTF-8");

        // 2. 读取可选参数 name，未传时给默认值
        String name = req.getParameter("name");
        if (name == null || name.trim().isEmpty()) {
            name = "同学";
        }

        // 3. 输出服务器时间与自定义信息
        PrintWriter out = resp.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html lang=\"zh-CN\"><head><meta charset=\"UTF-8\">");
        out.println("<title>Servlet 基础验证</title></head><body>");
        out.println("<h2>你好，" + name + "，来自 CampusSecondHand 的 /hello</h2>");
        out.println("<p>当前服务器时间：" + now() + "</p>");
        out.println("<p>请求方式：" + req.getMethod() + "，客户端地址：" + req.getRemoteAddr() + "</p>");
        out.println("<p>Servlet 实例哈希：" + System.identityHashCode(this) + "（多次刷新不变，说明是单实例多线程）</p>");
        out.println("</body></html>");
        out.flush();
    }

    private String now() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    }

    // 容器停止或应用卸载时调用一次
    @Override
    public void destroy() {
        System.out.println("[HelloServlet] destroy() —— 实例被销毁，时间 " + now());
    }
}
