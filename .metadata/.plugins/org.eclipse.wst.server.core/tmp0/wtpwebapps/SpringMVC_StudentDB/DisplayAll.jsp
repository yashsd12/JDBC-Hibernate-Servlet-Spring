<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.jsp.spring_mvc.studentdb.entity.Student" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%List<Student>  li = (List) request.getAttribute("studentkey");
%>

<table border="2px">
<tr>
<th>StudentId</th>
<th>StudentName</th>
<th>StudentEmail</th>
<th>StudenAge</th>
<th>StudentCourse</th>
<th>Update</th>
<th>Delete</th>
</tr>

<tr> 
<%for(Student student:li) {%>
<td><%=student.getStudentId() %></td>
<td><%=student.getStudentName() %></td>
<td><%=student.getStudentEmail() %></td>
<td><%=student.getStudentAge() %></td>
<td><%=student.getStudentCourse() %></td>
<td><a href="update-by-id?StudentId=<%=student.getStudentId() %>">Update</a></td>
<td><a href="Delete-by-id?StudentId=<%=student.getStudentId() %>">Delete</a></td>

</tr>
<%} %>
</table>
</body>
</html>