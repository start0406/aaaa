package com.campus.servlet;

import com.campus.dao.OrderDao;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

// 订单列表
public class OrderListServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("orderList", new OrderDao().findAll());
        request.getRequestDispatcher("/order_list.jsp").forward(request, response);
    }
}
