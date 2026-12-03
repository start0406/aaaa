package com.campus.servlet;

import com.campus.exception.BizException;
import com.campus.service.GoodsService;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

// 商品审核：通过(1) / 驳回(2)，状态流转规则由 GoodsService 校验
public class GoodsAuditServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final GoodsService service = new GoodsService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String msg = "";
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String action = request.getParameter("action");
            int status = "pass".equals(action) ? 1 : 2;
            String reason = "pass".equals(action) ? "审核通过" : request.getParameter("reason");
            service.audit(id, status, reason);
        } catch (NumberFormatException e) {
            msg = "参数错误";
        } catch (BizException e) {
            msg = e.getMessage();
        }
        response.sendRedirect(request.getContextPath() + "/goodsList?msg="
                + java.net.URLEncoder.encode(msg, "UTF-8"));
    }
}
