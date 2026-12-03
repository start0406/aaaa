package com.campus.servlet;

import com.campus.service.GoodsService;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

// 商品列表：取数据、放作用域、转发视图
public class GoodsListServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final GoodsService service = new GoodsService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("goodsList", service.listAll());
        request.getRequestDispatcher("/goods_list.jsp").forward(request, response);
    }
}
