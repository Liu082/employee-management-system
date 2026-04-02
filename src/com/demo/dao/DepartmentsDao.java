package com.demo.dao;

import com.demo.bean.Departments;
import com.demo.util.DBUtils;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DepartmentsDao {

    /**
     * 查询所有部门
     */
    public List<Departments> selectAll(String name) {
        List<Departments> departmentsList = new ArrayList<>();
        String sql = "SELECT * FROM departments where isdeleted = 0 and name like '%"+name+"%'";

        try (Connection conn = DBUtils.getConn();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rset = pstmt.executeQuery()) {

            while (rset.next()) {
                Departments dept = new Departments();
                dept.setId(rset.getInt("id"));
                dept.setName(rset.getString("name"));
                dept.setDescription(rset.getString("description"));
                dept.setManagername(rset.getString("managername"));
                dept.setBudget(rset.getString("budget"));
                dept.setCreatedat(rset.getString("createdat"));
                dept.setIsdeleted(rset.getString("isdeleted"));
                departmentsList.add(dept);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return departmentsList;
    }

    /**
     * 根据ID查询部门
     */
    public Departments selectById(int id) {
        String sql = "SELECT * FROM departments WHERE id = ?";

        try (Connection conn = DBUtils.getConn();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rset = pstmt.executeQuery();

            if (rset.next()) {
                Departments dept = new Departments();
                dept.setId(rset.getInt("id"));
                dept.setName(rset.getString("name"));
                dept.setDescription(rset.getString("description"));
                dept.setManagername(rset.getString("managername"));
                dept.setBudget(rset.getString("budget"));
                dept.setCreatedat(rset.getString("createdat"));
                dept.setIsdeleted(rset.getString("isdeleted"));
                return dept;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 插入新部门
     */
    public void insert(Departments dept) {
        String sql = "INSERT INTO departments (name, description, managername, budget, isdeleted) VALUES (?, ?, ?, ?, '0')";

        try (Connection conn = DBUtils.getConn();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, dept.getName());
            pstmt.setString(2, dept.getDescription());
            pstmt.setString(3, dept.getManagername());
            pstmt.setString(4, dept.getBudget());

            pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 更新部门信息
     */
    public void update(Departments dept) {
        String sql = "UPDATE departments SET  description = ?, managername = ?, budget = ? WHERE id = ?";

        try (Connection conn = DBUtils.getConn();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, dept.getDescription());
            pstmt.setString(2, dept.getManagername());
            pstmt.setString(3, dept.getBudget());
            pstmt.setInt(4, dept.getId());

            pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 删除部门
     */
    public void delete(String id) {
        String sql = "update departments set isdeleted = '1' WHERE id = ?";

        try (Connection conn = DBUtils.getConn();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, id);
            pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
