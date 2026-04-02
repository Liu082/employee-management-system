package com.demo.service;

import com.demo.bean.User;
import com.demo.dao.UserDao;

public class UserService {

    private UserDao dao = new UserDao();
    public String login(String username,String password){
        User user = dao.selectOne(username);
        if(user==null){
            return "用户名不存在";
        }
        if(user!=null && user.getPassword().equals(password)){
            return "登录成功";
        }
        return "请输入正确的密码";
    }
    public String reg(User user){
        User user1 = dao.selectOne(user.getUsername());
        if(user1!=null){
            return "注册失败,用户名已存在";
        }
        dao.insertUser(user);
        return "注册成功";
    }
    public User selectOne(String username){
        return dao.selectOne(username);
    }


}
