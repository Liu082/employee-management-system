<%@ page import="java.util.ArrayList" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html lang="zh">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>职工档案管理系统</title>

  <script type="text/javascript" src="./jquery-1.8.3.min.js"></script>
  <link rel="stylesheet" href="./bootstrap.css" >

</head>
<body>
<div class="container">
  <div class="title">
    <h1 style="font-size: 3em; color: #6384f6; text-align: center;">职工档案管理系统</h1>
    <div id="currentTime" style="font-size: 1.2em; color: #666; text-align: center; margin: 10px 0;"></div>
  </div>

  <div class="btn-group" style="display: flex; justify-content: center; align-items: center; margin: 20px 0;">
    <form action="showEmployees" method="post" style="display: flex; align-items: center; width: auto; ">
      <input type="text" class="form-control" id="name" name="name" placeholder="请输入员工名称" style="margin-right: 10px;">
      <input style="background-color: #007bff; border-color: #007bff; color: white;" type="submit" value="查询" class="btn btn-info">
    </form>
  </div>


  <table id="table1" class="table table-hover">
    <thead>
    <tr style="background-color: #007bff; color: white;">
      <th>员工姓名</th>
      <th>部门名称</th>
      <th>职位名称</th>
      <th>员工工资</th>
      <th>入职日期</th>
      <th>修改</th>
      <th>删除</th>
    </tr>
    </thead>

    <tbody>
    <c:forEach var="employees" items="${requestScope.list}">
      <tr>
        <td>${employees.name}</td>
        <td>${employees.department}</td>
        <td>${employees.position}</td>
        <td>${employees.salary}</td>
        <td>${employees.hiredate}</td>
        <td><a href="updEmployees?id=${employees.id}" class="btn btn-primary">修改</a></td>
        <td><a href="delEmployees?id=${employees.id}" class="btn btn-danger">删除</a></td>
      </tr>
    </c:forEach>
    </tbody>

  </table>
  <a style="width: 49%; padding: 5px 10px; font-size: 0.9em;" href="addEmp" class="btn btn-primary btn-sm">添加</a>
  <a style="width: 49%; padding: 5px 10px; font-size: 0.9em;" href="show" class="btn btn-danger btn-sm">部门管理</a>


</div>


</body>
</html>
<script>    function updateCurrentTime() {
  const now = new Date();
  const timeString = now.toLocaleString('zh-CN', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit',
    hour: '2-digit',
    minute: '2-digit',
    second: '2-digit',
    weekday: 'long'
  });
  document.getElementById('currentTime').textContent = timeString;
}

// 页面加载完成后开始显示时间
$(document).ready(function() {
  updateCurrentTime();
  // 每秒更新一次时间
  setInterval(updateCurrentTime, 1000);
});
</script>
