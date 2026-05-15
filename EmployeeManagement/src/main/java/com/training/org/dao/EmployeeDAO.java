package com.training.org.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.training.org.model.Employee;

public class EmployeeDAO {
	   public static List<Employee> getAllEmployees() {
	        List<Employee> list = new ArrayList<>();

	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");

	            Connection con = DriverManager.getConnection(
	                "jdbc:mysql://localhost:3306/employee", "root", "root"
	            );

	            Statement stmt = con.createStatement();
	            ResultSet rs = stmt.executeQuery("SELECT * FROM employee");

	            while (rs.next()) {
	                list.add(new Employee(
	                    rs.getInt("id"),
	                    rs.getString("name"),
	                    rs.getString("department"),
	                    rs.getDouble("salary")
	                ));
	            }

	            con.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return list;
	    }
}
