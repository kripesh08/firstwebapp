<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
<meta charset="UTF-8">
<title>Cookies example</title>
</head>
<body>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
<h2>Adding Cookies</h2>
<%
Cookie c1=new Cookie("name","John");
Cookie c2=new Cookie("age","24");
response.addCookie(c1);
response.addCookie(c2);
%>
<div class="container bg-primary text-center">
	<form action="cookiecontroller" method="post">
		<input type="submit" value="Display Cookie" class="btn btn-primary"/>
	</form>
</div>
</body>
</html>