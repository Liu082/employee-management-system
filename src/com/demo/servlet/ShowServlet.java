package com.demo.servlet;

import com.demo.service.DepartmentsService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/show")
public class ShowServlet extends HttpServlet {

    private DepartmentsService departmentsService = new DepartmentsService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //1.处理字符集
        request.setCharacterEncoding("UTF-8");
        //2.接受请求发送过来的参数
        String name = request.getParameter("name");
        if(name==null){
            name = "";
        }
        request.setAttribute("list",departmentsService.selectAll(name));
        request.getRequestDispatcher("welcome.jsp").forward(request,response);

    }
}
