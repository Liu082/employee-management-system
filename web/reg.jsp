<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html lang="zh">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>注册页面</title>
  <!-- 引入 Bootstrap 样式 -->
  <link rel="stylesheet" href="./bootstrap.css" >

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
  <style>
    body {
      color: #fff;
      font-family: 'Arial', sans-serif;
    }

    .form-container {
      background-color: rgba(255, 255, 255, 0.9);
      padding: 30px;
      border-radius: 10px;
      box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
      width: 100%;
      max-width: 450px;
      margin: 50px auto;
    }

    .form-container h1 {
      text-align: center;
      margin-bottom: 20px;
      font-size: 2.5rem;
      color: #333;
    }

    .form-container .btn {
      width: 100%;
      padding: 12px;
      font-size: 18px;
      border-radius: 8px;
    }

    .form-container .btn-primary {
      background-color: #2575fc;
      border: none;
    }

    .form-container .btn-primary:hover {
      background-color: #1e63d0;
    }

    .error-message {
      color: red;
      font-size: 1.2rem;
      text-align: center;
      margin-top: 20px;
    }

    .form-group label {
      font-weight: 500;
      margin-bottom: 10px;
    }

    .form-group input {
      border-radius: 8px;
      font-size: 16px;
    }

    .form-group input:focus {
      border-color: #2575fc;
      box-shadow: 0 0 5px rgba(37, 117, 252, 0.5);
    }

    .form-group a {
      text-decoration: none;
      color: #2575fc;
      font-weight: 500;
      text-align: center;
      display: block;
      margin-top: 15px;
    }
  </style>
</head>
<body>
<div class="form-container">
  <h1>欢迎注册</h1>

  <!-- 错误信息 -->
  <div class="error-message">
    <font style="font-size: 16px"><%= request.getAttribute("result") == null ? "" : request.getAttribute("result") %></font>
  </div>

  <form action="reg" method="post">
    <!-- 用户名输入框 -->
    <div class="form-group">
      <label for="username">用户名</label>
      <input type="text" class="form-control" name="username" id="username" placeholder="请输入用户名" value="" required>
    </div>

    <!-- 密码输入框 -->
    <div class="form-group">
      <label for="password">密码</label>
      <input type="password" class="form-control" name="password" id="password" placeholder="请输入密码" value="" required>
    </div>

    <!-- 提交按钮 -->
    <button type="submit" class="btn btn-primary">注册</button>

    <!-- 登录链接 -->
    <a href="login.jsp">已有账号？点击登录</a>
  </form>
</div>
</body>
</html>
