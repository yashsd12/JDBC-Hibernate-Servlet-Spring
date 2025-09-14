package com.jsp.jdbc.employeedb;

public class App {
	public static void main(String[] args) {
		EmployeeDao dao = new EmployeeDao();
		dao.addEmployee();
		dao.updateEmployeeSalaryById();
		dao.deletEmployeeById();
	}
}
