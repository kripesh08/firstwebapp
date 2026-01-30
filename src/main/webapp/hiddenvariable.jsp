<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<!DOCTYPE html>
<html>
<head>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
<meta charset="UTF-8">
<title>Hidden Variables</title>
</head>
<body>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
<div class="container bg-primary text-center">
	<form action="hservlet" method="post">
		<input type="hidden" name="h1" value="1"/>
		<input type="submit" value="Google" class="btn btn-primary"/>
	</form>
	<form action="hservlet" method="post">
		<input type="hidden" name="h1" value="2"/>
		<input type="submit" value="Mphasis" class="btn btn-primary"/>
	</form>
	<form action="hservlet" method="post">
		<input type="hidden" name="h1" value="3"/>
		<input type="submit" value="Amazon" class="btn btn-primary"/>
	</form>
	<form action="hservlet" method="post">
		<input type="hidden" name="h1" value="4"/>
		<input type="submit" value="Microsft" class="btn btn-primary"/>
	</form>
</div>
</body>
</html>