package com.demo.service;

import com.demo.bean.Departments;
import com.demo.dao.DepartmentsDao;
import com.demo.util.DBUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DepartmentsService {

    private DepartmentsDao departmentsDao = new DepartmentsDao();
    /**
     * 查询所有部门
     */
    public List<Departments> selectAll(String name) {
        return departmentsDao.selectAll( name);
    }

    /**
     * 根据ID查询部门
     */
    public Departments selectById(int id) {
        return departmentsDao.selectById( id);
    }

    /**
     * 插入新部门
     */
    public void insert(Departments dept) {
        departmentsDao.insert( dept);
    }

    /**
     * 更新部门信息
     */
    public void update(Departments dept) {
        departmentsDao.update( dept);
    }

    /**
     * 删除部门
     */
    public void delete(String id) {
        departmentsDao.delete( id);
    }
}
