
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<html>
<head>
    <title>Tasks</title>
</head>
<body>

<h1>My Tasks</h1>

<a href="${pageContext.request.contextPath}/create-task">
    Create Task
</a>

<br><br>

<form action="${pageContext.request.contextPath}/tasks" method="get">
    <input type="text" name="search" placeholder="Search tasks by title..." value="${param.search}">
    <button type="submit">Search</button>
    <a href="${pageContext.request.contextPath}/tasks">Clear</a>
</form>
<br>

<table border="1">

    <tr>
        <th>Title</th>
        <th>Description</th>
        <th>Completed</th>
        <th>Actions</th>
    </tr>

    <c:forEach items="${tasks}" var="task">

        <tr>

            <td>${task.title}</td>

            <td>${task.description}</td>

            <td>${task.completed}</td>

            <td>

                <a href="${pageContext.request.contextPath}/edit-task?id=${task.id}">
                    Edit
                </a>

                <a href="${pageContext.request.contextPath}/delete-task?id=${task.id}">
                    Delete
                </a>

                <a href="${pageContext.request.contextPath}/complete-task?id=${task.id}">
                    Complete
                </a>

            </td>

        </tr>

    </c:forEach>

</table>

<br>

<a href="${pageContext.request.contextPath}/logout">
    Logout
</a>

</body>
</html>

