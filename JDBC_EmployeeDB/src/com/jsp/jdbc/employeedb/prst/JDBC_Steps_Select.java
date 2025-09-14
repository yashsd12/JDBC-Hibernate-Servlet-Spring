package com.jsp.jdbc.employeedb.prst;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class JDBC_Steps_Select {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Connection conn = null;
		try {
			//Step1: Load and register the data
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//Step2: Establish connectioon 
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_employeedb?user=root&password=1234");
			
			//step3: Creat Statement
			PreparedStatement pst = conn.prepareStatement("SELECT * FROM employee");
			
			
			//Step4: Execution the query
			//boolean result = pst.execute();
			ResultSet rs = pst.executeQuery();
			
			System.out.println("employeeId\temployeeName\temployeeEmail\temployeeDesc\temployeeAge\temployeeSalary\t");
			//Step5:
			while (rs.next()) {
				System.out.print(rs.getInt(1)+"\t\t");
				System.out.print(rs.getString(2)+"\t\t");
				System.out.print(rs.getString(3)+"\t\t");
				System.out.print(rs.getString(4)+"\t\t");
				System.out.print(rs.getInt(5)+"\t\t");
				System.out.print(rs.getInt("employeeSalary"));
				System.out.println();
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}finally {
			if(conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}
	}
}
