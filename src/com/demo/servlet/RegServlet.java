package com.demo.servlet;

import com.demo.bean.User;
import com.demo.service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/reg")
public class RegServlet extends HttpServlet {

    private UserService userService = new UserService();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //1.处理字符集
        request.setCharacterEncoding("UTF-8");
        //2.接受请求发送过来的参数
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        //3.调用业务层的方法执行操作
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        String result = userService.reg(user);
        //4.根据结果转发
        if(result.equals("注册成功")){
            //转发welcome
            request.getRequestDispatcher("login.jsp").forward(request,response);
        }else{
            request.setAttribute("result",result);
            request.getRequestDispatcher("reg.jsp").forward(request,response);
        }
    }
}