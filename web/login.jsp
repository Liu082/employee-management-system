<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">

  <link rel="stylesheet" href="./bootstrap.css" >
  <title>登录</title>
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
      font-family: 'Roboto', sans-serif;
      display: flex;
      justify-content: center;
      align-items: center;
      height: 100vh;
      margin: 0;
      color: #fff;
    }

    .login-container {
      background-color: rgba(255, 255, 255, 0.8);
      padding: 40px;
      border-radius: 15px;
      box-shadow: 0 15px 25px rgba(0, 0, 0, 0.1);
      width: 100%;
      max-width: 400px;
    }

    .login-title {
      text-align: center;
      font-size: 30px;
      font-weight: 500;
      margin-bottom: 30px;
      color: #333;
    }

    .form-group {
      margin-bottom: 20px;
    }

    .form-label {
      font-weight: 500;
      margin-bottom: 8px;
    }

    .form-control {
      width: 100%;
      padding: 12px;
      font-size: 16px;
      border: 1px solid #ddd;
      border-radius: 8px;
      outline: none;
      transition: border-color 0.3s ease;
    }

    .form-control:focus {
      border-color: #2575fc; /* 蓝色聚焦效果 */
    }

    .btn-login {
      width: 100%;
      padding: 14px;
      background-color: #2575fc;
      border: none;
      border-radius: 8px;
      font-size: 18px;
      color: white;
      cursor: pointer;
      transition: background-color 0.3s ease;
    }

    .btn-login:hover {
      background-color: #1e63d0; /* 按钮悬停时颜色变化 */
    }

    .register-link {
      text-align: center;
      margin-top: 15px;
    }

    .register-link a {
      color: #2575fc;
      text-decoration: none;
      font-weight: 500;
    }

    .error-message {
      color: #f44336;
      font-size: 16px;
      text-align: center;
      margin-bottom: 20px;
    }
  </style>
</head>
<body>
<div class="login-container">
  <div class="login-title">欢迎登录</div>

  <!-- 显示错误信息 -->
  <div class="error-message">
    <font style="font-size: 16px"><%= request.getAttribute("result") == null ? "" : request.getAttribute("result") %></font>
  </div>

  <form action="login" method="post">
    <div class="form-group">
      <label for="username" class="form-label">用户名</label>
      <input type="text" class="form-control" name="username" id="username" placeholder="请输入用户名" value="" required>
    </div>

    <div class="form-group">
      <label for="password" class="form-label">密码</label>
      <input type="password" class="form-control" name="password" id="password" placeholder="请输入密码" value="" required>
    </div>

    <button type="submit" class="btn-login">登录</button>

    <div class="register-link">
      <a href="reg.jsp">没有账号？点击注册</a>
    </div>
  </form>
</div>
</body>
</html>
