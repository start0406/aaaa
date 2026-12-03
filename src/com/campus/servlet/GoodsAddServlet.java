package com.campus.servlet;

import com.campus.entity.Goods;
import com.campus.exception.BizException;
import com.campus.service.GoodsService;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

// 新增商品：只做取参 + 调 Service + 转发/重定向，规则由 GoodsService 负责
public class GoodsAddServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final GoodsService service = new GoodsService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        Goods g = new Goods();
        g.setTitle(request.getParameter("title"));
        g.setCategory(request.getParameter("category"));
        g.setDescription(request.getParameter("description"));
        g.setPrice(parseDouble(request.getParameter("price")));
        g.setImage(request.getParameter("image"));
        g.setSellerName(request.getParameter("sellerName"));
        g.setSellerId(parseInt(request.getParameter("sellerId")));

        try {
            service.add(g);
        } catch (BizException e) {
            // 业务异常：提示与已填写内容回填表单，不丢用户输入
            request.setAttribute("error", e.getMessage());
            request.setAttribute("goods", g);
            request.getRequestDispatcher("/goods_add.jsp").forward(request, response);
            return;
        }
        response.sendRedirect(request.getContextPath() + "/goodsList");
    }

    private int parseInt(String s) {
        try { return Integer.parseInt(s.trim()); } catch (Exception e) { return 0; }
    }

    private double parseDouble(String s) {
        try { return Double.parseDouble(s.trim()); } catch (Exception e) { return 0; }
    }
}
