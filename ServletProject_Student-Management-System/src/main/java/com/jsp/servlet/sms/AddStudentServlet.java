package com.jsp.servlet.sms;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/addstudent")
public class AddStudentServlet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		int studentId = Integer.parseInt(req.getParameter("studentId"));
		String studentName = req.getParameter("studentName");
		int studentAge = Integer.parseInt(req.getParameter("studentAge"));
		String studentEmail = req.getParameter("studentEmail");
		String studentCourse = req.getParameter("studentCourse");
		String studentCity = req.getParameter("studentCity");
			//jdbc step
		Connection con= null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con= DriverManager.getConnection("jdbc:mysql://localhost:3306/servlet_student_management_system","root","1234");
			PreparedStatement psmt = con.prepareStatement("insert into student values(?,?,?,?,?,?)");
			psmt.setInt(1,studentId);
			psmt.setString(2,studentName);
			psmt.setString(3,studentEmail);
			psmt.setInt(4,studentAge);
			psmt.setString(5,studentCourse);
			psmt.setString(6,studentCity);
			
			psmt.executeUpdate();
			resp.sendRedirect("index.jsp");
						
		} catch (ClassNotFoundException |SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				if (con!=null) {
					con.close();
				}
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
	}
	}
