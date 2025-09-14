package com.jsp.car.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class AddCarServlet extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		int cid= Integer.parseInt(req.getParameter("id"));
		int cost = Integer.parseInt(req.getParameter("price"));
		String Model= req.getParameter("model");
		String brand = req.getParameter("brand");
		
		Connection con= null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con= DriverManager.getConnection("jdbc:mysql://localhost:3306/servlet_car_db","root","1234");
			PreparedStatement psmt = con.prepareStatement("insert into car values(?,?,?,?)");
			psmt.setInt(1,cid);
			psmt.setString(2,Model);
			psmt.setString(3,brand);
			psmt.setInt(4,cost);
			
			int ri=psmt.executeUpdate();
			PrintWriter pw = res.getWriter();
			
			if (ri>0) {
				pw.print("<h1>" + ri + " record updated successfully</h1>");
			} else {
				pw.print("<h1>  no value inserted</h1>");
			}
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
