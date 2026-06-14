<%@page import="com.entity.Student"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<%@ include file='base.html'%>
</head>
<body>

	<%
	Student s = (Student) request.getAttribute("obj");
	%>
	<div class="container ">
		<%@ include file='navbar.html'%>
	</div>

	<div class="container">
		<h1>
			Are You Sure That You Want To Delete This Object : "<%=s.getName()%>"?
		</h1>

		<div class="text-center">
		<form action="delete?id=<%=s.getId()%>" method="POST">

			<input class="btn btn-danger btn-sm" type="submit" value="YES">

		</form>
	<br>
	

		<a href="list" class="btn btn-primary btn-sm">NO</a>
		
		
		</div>


	</div>





</body>
</html>