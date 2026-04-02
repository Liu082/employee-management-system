package com.demo.bean;

import java.util.Date;

public class User {

    private Integer id;
    private String username;
    private String password;
    private Date createdat;

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", createdat=" + createdat +
                '}';
    }

    // Getters and Setters for all fields
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Date getCreatedat() {
        return createdat;
    }

    public void setCreatedat(Date createdat) {
        this.createdat = createdat;
    }

    public User() {
    }

    public User(Integer id, String username, String password, Date createdat) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.createdat = createdat;
    }
}
