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
@WebServlet("/delete-student")
public class DeleteStudentServlet extends HttpServlet {
		@Override
		protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
			int studentId = Integer.parseInt(req.getParameter("studentId"));
			
				//jdbc step
			Connection con= null;
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				con= DriverManager.getConnection("jdbc:mysql://localhost:3306/servlet_student_management_system","root","1234");
				PreparedStatement psmt = con.prepareStatement("delete from student where studentId=?");
				
				psmt.setInt(1,studentId);
				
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
