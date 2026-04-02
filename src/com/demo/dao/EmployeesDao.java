package com.demo.dao;

import com.demo.bean.Employees;
import com.demo.util.DBUtils;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeesDao {

    /**
     * 查询所有员工
     */
    public List<Employees> selectAll(String name) {
        List<Employees> employeesList = new ArrayList<>();
        String sql = "SELECT * FROM employees where name like '%"+name+"%'";

        try (Connection conn = DBUtils.getConn();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rset = pstmt.executeQuery()) {

            while (rset.next()) {
                Employees emp = new Employees();
                emp.setId(rset.getInt("id"));
                emp.setName(rset.getString("name"));
                emp.setDepartment(rset.getString("department"));
                emp.setPosition(rset.getString("position"));
                emp.setSalary(rset.getString("salary"));
                emp.setHiredate(rset.getString("hiredate"));
                emp.setCreatedat(rset.getString("createdat"));
                employeesList.add(emp);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return employeesList;
    }

    /**
     * 根据ID查询员工
     */
    public Employees selectById(int id) {
        String sql = "SELECT * FROM employees WHERE id = ?";

        try (Connection conn = DBUtils.getConn();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rset = pstmt.executeQuery();

            if (rset.next()) {
                Employees emp = new Employees();
                emp.setId(rset.getInt("id"));
                emp.setName(rset.getString("name"));
                emp.setDepartment(rset.getString("department"));
                emp.setPosition(rset.getString("position"));
                emp.setSalary(rset.getString("salary"));
                emp.setHiredate(rset.getString("hiredate"));
                emp.setCreatedat(rset.getString("createdat"));
                return emp;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 插入新员工
     */
    public void insert(Employees emp) {
        String sql = "INSERT INTO employees (name, department, position, salary, hiredate) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBUtils.getConn();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, emp.getName());
            pstmt.setString(2, emp.getDepartment());
            pstmt.setString(3, emp.getPosition());
            pstmt.setString(4, emp.getSalary());
            pstmt.setString(5, emp.getHiredate());

            pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 更新员工信息
     */
    public void update(Employees emp) {
        String sql = "UPDATE employees SET name = ?, department = ?, position = ?, salary = ?, hiredate = ? WHERE id = ?";

        try (Connection conn = DBUtils.getConn();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, emp.getName());
            pstmt.setString(2, emp.getDepartment());
            pstmt.setString(3, emp.getPosition());
            pstmt.setString(4, emp.getSalary());
            pstmt.setString(5, emp.getHiredate());
            pstmt.setInt(6, emp.getId());

            pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 删除员工
     */
    public void delete(String id) {
        String sql = "DELETE FROM employees WHERE id = ?";

        try (Connection conn = DBUtils.getConn();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, id);
            pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
