package com.exceptionhandling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.mysql.cj.xdevapi.Statement;

public class TestCheckedException3 {
	public static void main(String args[]) throws ClassNotFoundException, SQLException {
		System.out.println("Main method started");
		
		//Step 1 : Load Driver class
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//Step 2 : Establish the connection
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/b77","root","root");
		
		Statement st =  (Statement) con.createStatement();
		
		String sql = "select * from student ";
				
		ResultSet rs =  ((java.sql.Statement) st).executeQuery(sql);
		
		while(rs.next()){
			System.out.println(rs.getInt(1));
			System.out.println(rs.getInt(2));
	
		}
	}
}
