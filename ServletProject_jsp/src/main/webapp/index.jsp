<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<!-- Declerative Tag -->
	
	<%!
		int a=10;
		String name="yash";
		String[] names={"sahil","deepak","sam" };
	%>
	
	<!-- Exprestion Tag -->
	
	<h2><%=a %></h2>
	<h2><%=name %></h2>
		
	<!-- Scriplet Tag -->
	
	<%for(String n:names) {%>
	<h3><%=n %></h3>
	<% }%>

</body>
</html>