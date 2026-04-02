package com.demo.bean;

public class Employees {
    private Integer id;
    private String name;           // 员工姓名
    private String department;     // 部门名称
    private String position;       // 职位名称
    private String salary;         // 员工工资
    private String hiredate;       // 入职日期
    private String createdat;      // 创建时间

    @Override
    public String toString() {
        return "Employees{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", position='" + position + '\'' +
                ", salary='" + salary + '\'' +
                ", hiredate='" + hiredate + '\'' +
                ", createdat='" + createdat + '\'' +
                '}';
    }

    // Getter和Setter方法
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public String getHiredate() {
        return hiredate;
    }

    public void setHiredate(String hiredate) {
        this.hiredate = hiredate;
    }

    public String getCreatedat() {
        return createdat;
    }

    public void setCreatedat(String createdat) {
        this.createdat = createdat;
    }

    public Employees() {
    }

    public Employees(Integer id, String name, String department, String position,
                     String salary, String hiredate, String createdat) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.position = position;
        this.salary = salary;
        this.hiredate = hiredate;
        this.createdat = createdat;
    }
}
