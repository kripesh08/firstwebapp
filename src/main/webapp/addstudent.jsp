<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page isELIgnored ="false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Student</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>

    <h1 class="text-center my-4">Add Student</h1>
    <c:out value="${msg}"/>

    <form action="Studentinsertcontroller" method="post" class="p-4 border rounded bg-white shadow-sm w-50 mx-auto">
        <div class="mb-3">
            <label for="id" class="form-label">Student ID</label>
            <input type="text" name="studentid" id="id" class="form-control"/>
        </div>
        <div class="mb-3">
            <label for="id1" class="form-label">First Name</label>
            <input type="text" name="fname" id="id1" class="form-control"/>
        </div>
        <div class="mb-3">
            <label for="id2" class="form-label">Last Name</label>
            <input type="text" name="lname" id="id2" class="form-control"/>
        </div>
        <div class="mb-3">
            <label for="id3" class="form-label">DOB</label>
            <input type="text" name="dob" id="id3" class="form-control"/>
        </div>
        <div class="d-grid mb-3">
            <input type="submit" value="Add Student" class="btn btn-primary"/>
        </div>
    </form>
    <form action="StudentController" method="post" class="mt-3 w-50 mx-auto">
	    <div class="d-grid">
	        <input type="submit" value="Back to Home" class="btn btn-secondary"/>
	    </div>
	</form>

</body>
</html>
