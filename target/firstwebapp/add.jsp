<%@page import="p2.AddDTO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add two numbers</title>
</head>
<body style="justify-items:center">
<%
	AddDTO ob = new AddDTO();
	String msg = "";
	if(request.getAttribute("a1")!=null){
		ob=(AddDTO)request.getAttribute("a1");
	}
	if(request.getAttribute("error")!=null){
		msg=(String)request.getAttribute("error");
	}
%>
	<h1>Addition of two numbers using MVC</h1>
	<%= msg %>
	<form action='Addcontroller' method='post'>
		<div>
			Enter number 1:<input type='text' name='a1' value='<%= ob.getNum1() %>'/>
		</div>
		<div>
			Enter number 2:<input type='text' name='a2' value='<%= ob.getNum2() %>'/>
		</div>
		<div>
			Result:<input type='text' name='a3' value='<%= ob.getNum3() %>'/>
		</div>
		<div>
			<input type='submit' name='submit' value='ADD'/>
		</div>
	</form>
</body>
</html>