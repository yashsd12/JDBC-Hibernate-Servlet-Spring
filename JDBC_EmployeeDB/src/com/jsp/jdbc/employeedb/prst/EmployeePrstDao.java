package com.jsp.jdbc.employeedb.prst;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class EmployeePrstDao {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Connection conn = null;
		try {
			//Step1: Load and register the data
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//Step2: Establish connectioon 
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_employeedb?user=root&password=1234");
			
			//step3: Creat Statement
			PreparedStatement pst = conn.prepareStatement("INSERT INTO employee VALUES(?,?,?,?,?,?)");
			
			System.out.println("Enter Employee ID:");
			pst.setInt(1, sc.nextInt());
			System.out.println("Enter Employee Name:");
			pst.setString(2, sc.next());
			System.out.println("Enter Employee Email:");
			pst.setString(3, sc.next());
			System.out.println("Enter Employee Desc:");
			pst.setString(4, sc.next());
			System.out.println("Enter Employee Age:");
			pst.setInt(5, sc.nextInt());
			System.out.println("Enter Employee Salary");
			pst.setInt(6, sc.nextInt());
			
			//Step4: Execution the query
			boolean result = pst.execute();
			
			//Step5:
			if (result==false) {
				System.out.println("Data inserted");
			} else {
				System.out.println("Data not inserted");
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
