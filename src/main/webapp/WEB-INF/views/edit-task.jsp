<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Edit Task</title>
</head>
<body>
<h2>Edit Task</h2>

<form action="${pageContext.request.contextPath}/edit-task" method="post">
    <input type="hidden" name="id" value="${task.id}">

    <label for="title">Title:</label><br>
    <input type="text" id="title" name="title" value="${task.title}" required><br><br>

    <label for="description">Description:</label><br>
    <textarea id="description" name="description" rows="4" cols="30">${task.description}</textarea><br><br>


    <input type="hidden" name="completed" value="${task.completed}">

    <button type="submit">Update Task</button>
    <a href="${pageContext.request.contextPath}/tasks">Cancel</a>
</form>
</body>
</html>
