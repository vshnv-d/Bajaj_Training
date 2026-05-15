package com.training.org;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbCon {

	public static Connection getConnection() throws Exception{
		 String url = "jdbc:mysql://localhost:3306/customer";
		 String username = "root";
		 String password = "root";
		 
		 return DriverManager.getConnection(url, username, password);
	}
}
