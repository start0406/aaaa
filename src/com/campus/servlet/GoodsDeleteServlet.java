package com.campus.servlet;

import com.campus.exception.BizException;
import com.campus.service.GoodsService;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

// 下架商品（软删除）：状态改 4，提示通过 query 参数回显到列表页
public class GoodsDeleteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final GoodsService service = new GoodsService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String msg = "";
        try {
            service.offline(Integer.parseInt(request.getParameter("id")));
        } catch (NumberFormatException e) {
            msg = "参数错误";
        } catch (BizException e) {
            msg = e.getMessage();
        }
        response.sendRedirect(request.getContextPath() + "/goodsList?msg="
                + java.net.URLEncoder.encode(msg, "UTF-8"));
    }
}
