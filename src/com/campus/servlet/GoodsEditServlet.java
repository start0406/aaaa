package com.campus.servlet;

import com.campus.dao.GoodsDao;
import com.campus.entity.Goods;
import com.campus.exception.BizException;
import com.campus.service.GoodsService;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

// 编辑商品：GET 回显，POST 保存（保存同样走 GoodsService 校验）
public class GoodsEditServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final GoodsService service = new GoodsService();
    private final GoodsDao dao = new GoodsDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = parseInt(request.getParameter("id"));
        Goods g = dao.findById(id);
        if (g != null) {
            request.setAttribute("goods", g);
            request.getRequestDispatcher("/goods_edit.jsp").forward(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/goodsList");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        Goods g = new Goods();
        g.setId(parseInt(request.getParameter("id")));
        g.setTitle(request.getParameter("title"));
        g.setCategory(request.getParameter("category"));
        g.setDescription(request.getParameter("description"));
        g.setPrice(parseDouble(request.getParameter("price")));
        g.setImage(request.getParameter("image"));

        try {
            service.update(g);
        } catch (BizException e) {
            request.setAttribute("error", e.getMessage());
            request.setAttribute("goods", g);
            request.getRequestDispatcher("/goods_edit.jsp").forward(request, response);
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
