package com.jsp.jdbc.employeedb;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class EmployeeDao {
	public static Connection buildConnection() {
		
		Connection conn = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_employeedb","root","1234");
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return conn;
	}

	public void addEmployee() {
		Connection conn = buildConnection();
		try {
			Statement st = conn.createStatement();
			boolean result = st.execute(
					"INSERT INTO employee VALUES(122,'Ram','ram@gmail.com','SDE2',42,700000)");
			System.out.println(result);
			if(result == false) {
				System.out.println("Data inserted Successfullu!!");
			}
			else {
				System.out.println("Data not inserted!!");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}
	}
	public void deletEmployeeById() {
		Connection conn = buildConnection();
		try {
			Statement st = conn.createStatement();
			int nord = st.executeUpdate("Delete from employee where employeeId=122");
			System.out.println(nord+ " records deleted");

		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}
	}

	
	public void updateEmployeeSalaryById() {
		Connection conn = buildConnection();

		try {
			Statement st = conn.createStatement();
			int noru = st.executeUpdate("update employee set employeeSalary=60000 where employeeId=121");
			System.out.println(noru + "no of salary updated");

		} 
		catch (SQLException e) {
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
	public void updateSalaryBetweenAge() {
		Connection conn = buildConnection();
		Scanner sc = new Scanner(System.in);
		try {
			PreparedStatement pst = conn.prepareStatement("select * from employee where employeeAge between ? and ?");
			pst.setInt(1, sc.nextInt());
			pst.setInt(2, sc.nextInt());
			ResultSet rs=pst.executeQuery();
			while(rs.next()) {
				int employeeId= rs.getInt("employeeId");
				int employeeSalary= rs.getInt("employeesalary");
				pst=conn.prepareStatement("update employee set employeeSalary=? where employeeId=?");
		//		pst.setInt(1, currentsalary+1000000);
				pst.setInt(2, employeeId);
				pst.execute();
				
			}
		} 	
		catch (SQLException e) {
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
		public void findEmployeeById() {

		}
}
