package com.jsp.servlet.sms;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/save-updated-student")
public class SaveUpdateStudentServlet extends HttpServlet{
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
				PreparedStatement psmt = con.prepareStatement("update student set studentName=?,studentEmail=?,studentAge=?,studentCourse=?,studentCity=? where studentId=?");
				
				psmt.setString(1,studentName);
				psmt.setString(2,studentEmail);
				psmt.setInt(3,studentAge);
				psmt.setString(4,studentCourse);
				psmt.setString(5,studentCity);
				psmt.setInt(6,studentId);
				
				psmt.executeUpdate();
				resp.sendRedirect("display-all-students");
							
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

