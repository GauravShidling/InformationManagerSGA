<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Students</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <h1>Students</h1>
    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/students/new">Add Student</a>
        <a href="${pageContext.request.contextPath}/courses">View Courses</a>
    </div>
    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Courses</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${students}" var="student">
            <tr>
                <td>${student.id}</td>
                <td>${student.name}</td>
                <td>${student.email}</td>
                <td>
                    <c:forEach items="${student.courses}" var="course" varStatus="status">
                        ${course.title}<c:if test="${!status.last}">, </c:if>
                    </c:forEach>
                </td>
                <td><a href="${pageContext.request.contextPath}/students/${student.id}/edit">Edit</a></td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>
