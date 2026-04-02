package com.demo.servlet;

import com.demo.service.DepartmentsService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/upd")
public class UpdServlet extends HttpServlet {

    private DepartmentsService departmentsService = new DepartmentsService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //1.处理字符集
        request.setCharacterEncoding("UTF-8");
        //2.接受请求发送过来的参数
        String id = request.getParameter("id");
        request.setAttribute("departments",departmentsService.selectById(Integer.parseInt(id)));
        request.getRequestDispatcher("update.jsp").forward(request,response);
    }
}