<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page isELIgnored ="false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Student</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>

    <div class="container d-flex justify-content-center align-items-center vh-100">
        <div class="w-50"> 
            <h1 class="text-center my-4">Edit Student</h1>
            <c:out value="${msg}"/>
            <form action="Studentinsertcontroller" method="post" class="p-4 border rounded bg-white shadow-sm">
                <div class="mb-3">
                    <label for="id" class="form-label">Student ID</label>
                    <input type="text" name="studentid" id="id" class="form-control"
                           value="<%= request.getParameter("a1")%>"/>
                </div>
                <div class="mb-3">
                    <label for="id1" class="form-label">First Name</label>
                    <input type="text" name="fname" id="id1" class="form-control"
                           value="<%= request.getParameter("a2")%>"/>
                </div>
                <div class="mb-3">
                    <label for="id2" class="form-label">Last Name</label>
                    <input type="text" name="lname" id="id2" class="form-control"
                           value="<%= request.getParameter("a3")%>"/>
                </div>
                <div class="mb-3">
                    <label for="id3" class="form-label">DOB</label>
                    <input type="text" name="dob" id="id3" class="form-control"
                           value="<%= request.getParameter("a4")%>"/>
                </div>
                <input type="hidden" name="e" value="1"/>
                <div class="d-grid">
                    <input type="submit" value="Save Changes" class="btn btn-primary"/>
                </div>
            </form>
        </div>
    </div>
</body>
</html>