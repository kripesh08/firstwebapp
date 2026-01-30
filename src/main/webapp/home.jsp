<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page isELIgnored ="false" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Home Page</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
	
    <nav class="navbar navbar-expand-lg p-2 navbar-dark bg-dark">
        <div class="container-fluid">
            <a class="navbar-brand" href="#">MyApp</a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" 
                    data-bs-target="#navbarNav" aria-controls="navbarNav" 
                    aria-expanded="false" aria-label="Toggle navigation">
                <span class="navbar-toggler-icon"></span>
            </button>
            
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav ms-auto align-items-center">
                    <!-- Username first -->
                    <li class="nav-item me-3">
                        <span class="navbar-text text-white">
                            <c:if test="${not empty sessionScope.uname}">
                                <strong>${sessionScope.uname}</strong>
                            </c:if>
                        </span>
                    </li>
                    <!-- Logout button -->
                    <li class="nav-item">
                        <form action="LogoutController" method="post" style="display:inline;">
                            <button type="submit" class="btn btn-danger btn-sm">Logout</button>
                        </form>
                    </li>
                </ul>
            </div>
        </div>
    </nav>

    <div class="container mt-5">
        <!-- Add Student button above table -->
        <div class="mb-3 text-end">
            <a href="addstudent.jsp" class="btn btn-success">Add Student</a>
        </div>

        <div class="text-center">
            <c:if test="${list1!=null}">
                <table class="table table-bordered table-hover">
                    <thead class="table-dark">
                        <tr>
                            <th>Student ID</th>
                            <th>First Name</th>
                            <th>Last Name</th>
                            <th>Date Of Birth</th>
                            <th>Edit</th>
                            <th>Delete</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="l2" items="${list1}">
                            <tr>
                                <td>${l2.studentid}</td>
                                <td>${l2.firstname}</td>
                                <td>${l2.lastname}</td>
                                <td>${l2.studentdob}</td>
                                <td>
                                    <a href="edit.jsp?a1=${l2.studentid}&a2=${l2.firstname}&a3=${l2.lastname}&a4=${l2.studentdob}" 
                                       class="btn btn-dark btn-sm">Edit</a>
                                </td>
                                <td>
                                    <form action="Studentinsertcontroller" method="post" style="display:inline">
                                        <input type="hidden" name="d" value="2"/>
                                        <input type="hidden" name="studentid" value="${l2.studentid}"/>
                                        <button type="submit" class="btn btn-danger btn-sm">Delete</button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:if>
        </div>
    </div>

    <footer class="bg-dark text-white text-center py-3 mt-auto fixed-bottom">
        <div class="container">
            Footer
        </div>
    </footer>

</body>
</html>
