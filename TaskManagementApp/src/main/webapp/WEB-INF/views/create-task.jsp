<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Create Task</title>
</head>
<body>
<h2>Add a New Task</h2>

<form action="${pageContext.request.contextPath}/create-task" method="post">
    <label for="title">Title:</label><br>
    <input type="text" id="title" name="title" required><br><br>

    <label for="description">Description:</label><br>
    <textarea id="description" name="description" rows="4" cols="30"></textarea><br><br>

    <button type="submit">Save Task</button>
    <a href="${pageContext.request.contextPath}/tasks">Cancel</a>
</form>
</body>
</html>
