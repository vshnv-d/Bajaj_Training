package com.training.org;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class JdbcInsertData {
	
//	public static void main(String[] args) {
//		
//		try {
//			Class.forName("com.mysql.cj.jdbc.Driver");
//			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/company", "root", "root");
//			
//			String query = "Insert Into employee(name, salary) VALUES(?, ?)";
//			PreparedStatement ps = con.prepareStatement(query);
//			ps.setString(1,  "John");
//			ps.setString(2, "50000");
//			
//			int rows = ps.executeUpdate();
//			System.out.println(rows+" record inserted");
//			
//		}catch(Exception e) {
//			e.printStackTrace();
//		}
		
//	}
}
