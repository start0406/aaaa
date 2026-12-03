package com.campus.servlet;

import com.campus.dao.ReportDao;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

// 举报列表
public class ReportListServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("reportList", new ReportDao().findAll());
        request.getRequestDispatcher("/report_list.jsp").forward(request, response);
    }
}
