<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html lang="zh">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>修改</title>

  <style>
    /* 设置背景图片 */
    body {
      background-image: url('./1.jpg'); /* 图片的路径 */
      background-size: cover; /* 背景图片覆盖整个页面 */
      background-position: center; /* 背景图片居中显示 */
      background-repeat: no-repeat; /* 背景图片不重复 */
      height: 100vh; /* 高度设置为视口的高度 */
      margin: 0; /* 去除默认边距 */
    }
  </style>
  <link rel="stylesheet" href="./bootstrap.css" >
  <script type="text/javascript" src="./jquery-1.8.3.min.js"></script>
  <style>
    body {
      background-color: #f4f6f9;
      font-family: 'Arial', sans-serif;
    }

    .container {
      margin-top: 50px;
      background-color: white;
      border-radius: 8px;
      padding: 30px;
      box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
    }

    .form-group {
      margin-bottom: 25px;
    }

    .form-control {
      border-radius: 5px;
      box-shadow: inset 0 1px 2px rgba(0, 0, 0, 0.1);
    }

    .title {
      text-align: center;
      font-size: 2rem;
      color: #333;
      margin-bottom: 30px;
    }

    .table th {
      background-color: #007bff;
      color: white;
    }

    .table td, .table th {
      text-align: center;
      vertical-align: middle;
    }

    .btn-info {
      background-color: #007bff;
      border: none;
      color: white;
      transition: background-color 0.3s;
    }

    .btn-info:hover {
      background-color: #0056b3;
    }

    select.form-control {
      border-radius: 5px;
    }

    .btn-submit {
      width: 100%;
      padding: 10px;
      font-size: 16px;
    }
  </style>
</head>
<body>
<div class="container">
  <!-- 标题 -->
  <div class="title">
    <h1>修改</h1>
  </div>

  <!-- 表单部分 -->
  <form action="update" method="post">
    <table class="table table-hover">
      <input type="hidden" class="form-control" name="id" id="id" value="${requestScope.departments.id}">
      <tr>
        <td><label for="name">部门名称</label></td>
        <td><input type="text" disabled class="form-control" name="name" id="name" value="${requestScope.departments.name}" required></td>
      </tr>
      <tr>
        <td><label for="description">部门描述</label></td>
        <td><input type="text" class="form-control" name="description" id="description" value="${requestScope.departments.description}" required></td>
      </tr>
      <tr>
        <td><label for="managername">部门经理姓名</label></td>
        <td><input type="text" class="form-control" name="managername" value="${requestScope.departments.managername}" id="managername" required></td>
      </tr>
      <tr>
        <td><label for="budget">部门预算</label></td>
        <td><input type="text" class="form-control" name="budget" id="budget" value="${requestScope.departments.budget}" required></td>
      </tr>
    </table>

    <div class="form-group">
      <input type="submit" value="修改" class="btn btn-info btn-submit">
    </div>
  </form>
</div>
</body>
</html>
