<%@page import="p2.StudentDTO"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page isELIgnored ="false" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Details</title>
</head>
<body style = "justify-items:center">

<h1>Student Details</h1>
<form action = "StudentController" method="post">
	<div>
		<input type='submit' value='Display Student Details'/>
	</div>
</form>
<c:if test="${list1!=null}">
<table border = "1" style="padding:2px">
	<tr>
		<th>Student ID:</th><th>First Name</th><th>Last Name</th><th>Date Of Birth</th>
	</tr>
	<c:forEach var ="l2" items="${list1}">
		<tr>
			<td>${l2.studentid}</td>
			<td>${l2.firstname}</td>
			<td>${l2.lastname}</td>
			<td>${l2.studentdob}</td>
		</tr>
	</c:forEach>
</table>
</c:if>
<a href="addstudent.jsp" style="display:flex;justify-items:center">
	<input type="button" value="Add Student"/>
</a>
</body>
</html>