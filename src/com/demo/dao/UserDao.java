package com.demo.dao;

import com.demo.bean.User;
import com.demo.util.DBUtils;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class UserDao {

    public User selectOne(String username){
        User user = null;
        try (Connection conn = DBUtils.getConn();){
            Statement stat = conn.createStatement();
            String sql = "select * from user where username='"+username+"'";
            ResultSet rset = stat.executeQuery(sql);
            if(rset.next()){
                user = new User();
                user.setId(rset.getInt("id"));
                user.setUsername(rset.getString("username"));
                user.setPassword(rset.getString("password"));
                user.setCreatedat(rset.getDate("createdat"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return user;
    }
    public void insertUser(User user){
        try (Connection conn = DBUtils.getConn();){
            Statement stat = conn.createStatement();
            String sql = "insert into user(username,password) values('"+user.getUsername()+"','"+user.getPassword()+"')";
            stat.executeUpdate(sql);

        }catch (Exception e){
            e.printStackTrace();
        }
    }

}
