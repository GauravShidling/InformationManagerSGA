<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Student</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container form-container">
    <h1>Add Student</h1>
    <form method="post" action="${pageContext.request.contextPath}/students">
        <label>Name</label>
        <input type="text" name="name" value="${student.name}" required>

        <label>Email</label>
        <input type="email" name="email" value="${student.email}" required>

        <label>Enroll Courses</label>
        <c:forEach items="${courses}" var="course">
            <div class="checkbox-group">
                <input type="checkbox" id="course-${course.id}" name="courseIds" value="${course.id}">
                <label for="course-${course.id}">${course.title}</label>
            </div>
        </c:forEach>

        <button type="submit">Save Student</button>
    </form>
    <a href="${pageContext.request.contextPath}/students">Back to Students</a>
</div>
</body>
</html>
