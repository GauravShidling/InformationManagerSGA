<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Update Course</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container form-container">
    <h1>Update Course</h1>
    <form method="post" action="${pageContext.request.contextPath}/courses/${course.id}">
        <label>Title</label>
        <input type="text" name="title" value="${course.title}" required>

        <label>Description</label>
        <textarea name="description" rows="4" required>${course.description}</textarea>

        <button type="submit">Update Course</button>
    </form>
    <a href="${pageContext.request.contextPath}/courses">Back to Courses</a>
</div>
</body>
</html>
