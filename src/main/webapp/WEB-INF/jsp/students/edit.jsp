<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Update Student</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container form-container">
    <h1>Update Student</h1>
    <form method="post" action="${pageContext.request.contextPath}/students/${student.id}">
        <label>Name</label>
        <input type="text" name="name" value="${student.name}" required>

        <label>Email</label>
        <input type="email" name="email" value="${student.email}" required>

        <label>Enrolled Courses</label>
        <c:forEach items="${courses}" var="course">
            <div class="checkbox-group">
                <input type="checkbox" id="course-${course.id}" name="courseIds" value="${course.id}"
                       <c:if test="${selectedCourseIds.contains(course.id)}">checked</c:if>>
                <label for="course-${course.id}">${course.title}</label>
            </div>
        </c:forEach>

        <button type="submit">Update Student</button>
    </form>
    <a href="${pageContext.request.contextPath}/students">Back to Students</a>
</div>
</body>
</html>
