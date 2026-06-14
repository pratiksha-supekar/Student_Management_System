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
Student s=(Student) request.getAttribute("obj");

%>





    <div class="container ">
		<%@ include file='navbar.html'%>
	</div>
   
   <div class="container mt-5">
	<center><h1>Edit Student Details Here</h1></center>
		<form action="edit?id=<%=s.getId() %>" method="POST">
			<div class="form-group">
				<label for="inputName">Student Name</label>
				 <input type="text"
					name="sname" value="<%= s.getName() %>" class="form-control" id="inputName"
					aria-describedby="emailHelp" placeholder="Enter Student Name" /> 
					
					<div class="form-group">
					<label
					for="inputMarks">Student Marks</label> 
					<input type="text"
					name="smarks" value="<%= s.getMarks() %>" class="form-control" id="inputMarks"
					aria-describedby="emailHelp" placeholder="Enter Student Marks" />
					</div>
					
					<div class="form-group">
					<label
					for="inputrollNum">Student Roll No </label> 
					<input type="text"
					name="srollnum" value="<%= s.getRollNum() %>" class="form-control" id="inputrollNum"
					aria-describedby="emailHelp" placeholder="Enter Student Roll Num" />
					</div>
					 
					</div>

			<center><button type="submit" class="btn btn-primary">Edit</button></center>
		</form>
	</div>


</body>
</html>