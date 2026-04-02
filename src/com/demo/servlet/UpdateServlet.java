package com.demo.servlet;



import com.demo.bean.Departments;
import com.demo.service.DepartmentsService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/update")
public class UpdateServlet extends HttpServlet {

    private DepartmentsService departmentsService = new DepartmentsService();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //1.处理字符集
        request.setCharacterEncoding("UTF-8");
        String id = request.getParameter("id");
        String name = request.getParameter("name");
        String description = request.getParameter("description");
        String managername = request.getParameter("managername");
        String budget =  request.getParameter("budget");
        Departments departments = new Departments(new Integer( id),name,description,managername,budget,"","");
        departmentsService.update(departments);
        request.setAttribute("list",departmentsService.selectAll(""));
        request.getRequestDispatcher("welcome.jsp").forward(request,response);

    }
}