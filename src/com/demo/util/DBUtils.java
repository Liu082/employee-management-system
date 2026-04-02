package com.demo.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtils {
	public static Connection getConn() 
			throws Exception {
		Class.forName("com.mysql.jdbc.Driver");
		Connection conn = 
				DriverManager.getConnection(
						"jdbc:mysql://localhost:3306/test?useUnicode=true&characterEncoding=utf-8&serverTimezone=Asia/Shanghai",
						"root", "root");
		return conn;
	}

}



