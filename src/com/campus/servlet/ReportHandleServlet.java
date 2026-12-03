package com.campus.servlet;

import com.campus.dao.GoodsDao;
import com.campus.dao.ReportDao;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

// 处理举报：核实/驳回
public class ReportHandleServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            int goodsId = parseInt(request.getParameter("goodsId"));
            String action = request.getParameter("action");
            int status = "confirm".equals(action) ? 1 : 2;  // 1核实 2驳回

            String result;
            if (status == 1) {
                result = request.getParameter("result");
                if (result == null || result.trim().isEmpty()) {
                    result = "举报属实，已下架该商品";
                }
                // 核实通过：同时把对应商品下架（status=3）
                if (goodsId > 0) {
                    new GoodsDao().audit(goodsId, 3, "被举报核实，已下架");
                }
            } else {
                result = request.getParameter("result");
                if (result == null || result.trim().isEmpty()) {
                    result = "举报不成立，已驳回";
                }
            }

            new ReportDao().handle(id, status, result);
        } catch (Exception ignored) {
        }
        response.sendRedirect("reportList");
    }

    private int parseInt(String s) {
        try { return Integer.parseInt(s.trim()); } catch (Exception e) { return 0; }
    }
}
