<%@page import="p2.StudentDTO"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Details</title>
</head>
<body style = "justify-items:center">
<% 
	List<StudentDTO> l1=null;
	String msg = "";
	if(request.getAttribute("list1")!=null){
		l1 = (List<StudentDTO>)request.getAttribute("list1");
	}
	if(request.getAttribute("error")!=null){
		msg=(String)request.getAttribute("error");
	}
%>
<h1>Student Details</h1>
<%= msg %>
<form action = "StudentController" method="post">
	<div>
		<input type='submit' value='Display Student Details'/>
	</div>
</form>
<%
	if(l1!=null){
	%>
	<table border = "1" style="padding:2px">
	<tr><th>Student ID:</th><th>First Name</th><th>Last Name</th><th>Date Of Birth</th></tr>
	<%
		for(StudentDTO l2:l1){
			
			
	%>
		<tr><td><%= l2.getStudentid() %> </td><td> <%= l2.getFirstname() %> </td>
		<td> <%= l2.getLastname() %> </td><td> <%= l2.getStudentdob() %></td></tr>
	<%
		}
	%>
	</table>
	<%
	}
%>
</body>
</html>