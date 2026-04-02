package com.demo.servlet;



import com.demo.bean.Employees;
import com.demo.service.EmployeesService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/updateEmployees")
public class UpdateEmployeesServlet extends HttpServlet {

    private EmployeesService employeesService = new EmployeesService();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //1.处理字符集
        request.setCharacterEncoding("UTF-8");
        String id = request.getParameter("id");
        String name = request.getParameter("name");
        String department = request.getParameter("department");
        String position = request.getParameter("position");
        String salary =  request.getParameter("salary");
        String hiredate =  request.getParameter("hiredate");
        Employees employees = new Employees(new Integer( id),name,department,position,salary,hiredate,"");
        employeesService.update(employees);
        request.setAttribute("list",employeesService.selectAll(""));
        request.getRequestDispatcher("employeesWelcome.jsp").forward(request,response);

    }
}