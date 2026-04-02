package com.demo.service;

import com.demo.bean.Employees;
import com.demo.dao.EmployeesDao;

import java.util.List;

public class EmployeesService {

    private EmployeesDao employeesDao = new EmployeesDao();

    public List<Employees> selectAll(String name) {
        return employeesDao.selectAll( name);
    }


    public Employees selectById(int id) {
        return employeesDao.selectById( id);
    }


    public void insert(Employees employees) {
        employeesDao.insert( employees);
    }


    public void update(Employees employees) {
        employeesDao.update( employees);
    }


    public void delete(String id) {
        employeesDao.delete( id);
    }
}
