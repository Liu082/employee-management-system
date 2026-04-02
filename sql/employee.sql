-- 员工管理系统数据库脚本
-- 创建数据库
CREATE DATABASE IF NOT EXISTS employee_management DEFAULT CHARACTER SET utf8mb4;

USE employee_management;

-- 用户表（登录注册）
CREATE TABLE user (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(50) NOT NULL
);

-- 部门表
CREATE TABLE department (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    manager VARCHAR(50),
    description TEXT
);

-- 员工表
CREATE TABLE employee (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    gender VARCHAR(10),
    age INT,
    dept_id INT,
    phone VARCHAR(20),
    address VARCHAR(255),
    entry_date DATE,
    FOREIGN KEY (dept_id) REFERENCES department(id)
);

-- 初始化测试数据
INSERT INTO user(username,password) VALUES ('admin','123456');
INSERT INTO department(name,manager,description) VALUES ('技术部','张三','负责软件开发');
INSERT INTO employee(name,gender,age,dept_id,phone,address,entry_date)
VALUES ('李四','男',22,1,'13800138000','北京市','2024-01-01');