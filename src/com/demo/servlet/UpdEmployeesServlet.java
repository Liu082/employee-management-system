package com.demo.servlet;

import com.demo.service.DepartmentsService;
import com.demo.service.EmployeesService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/updEmployees")
public class UpdEmployeesServlet extends HttpServlet {

    private EmployeesService employeesService = new EmployeesService();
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
        request.setAttribute("departmentsList",departmentsService.selectAll(""));
        request.setAttribute("employees",employeesService.selectById(Integer.parseInt(id)));
        request.getRequestDispatcher("updateEmployees.jsp").forward(request,response);
    }
}