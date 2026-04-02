package com.demo.bean;

public class Departments {
    private Integer id;
    private String name;           // 部门名称
    private String description;    // 部门描述
    private String managername;    // 部门经理姓名
    private String budget;         // 部门预算
    private String createdat;      // 创建时间
    private String isdeleted;      // 删除状态

    @Override
    public String toString() {
        return "Departments{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", managername='" + managername + '\'' +
                ", budget='" + budget + '\'' +
                ", createdat='" + createdat + '\'' +
                ", isdeleted='" + isdeleted + '\'' +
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getManagername() {
        return managername;
    }

    public void setManagername(String managername) {
        this.managername = managername;
    }

    public String getBudget() {
        return budget;
    }

    public void setBudget(String budget) {
        this.budget = budget;
    }

    public String getCreatedat() {
        return createdat;
    }

    public void setCreatedat(String createdat) {
        this.createdat = createdat;
    }

    public String getIsdeleted() {
        return isdeleted;
    }

    public void setIsdeleted(String isdeleted) {
        this.isdeleted = isdeleted;
    }

    public Departments() {
    }

    public Departments(Integer id, String name, String description, String managername, String budget, String createdat, String isdeleted) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.managername = managername;
        this.budget = budget;
        this.createdat = createdat;
        this.isdeleted = isdeleted;
    }
}
