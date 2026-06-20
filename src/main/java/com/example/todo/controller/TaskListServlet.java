package com.example.todo.controller;

import com.example.todo.model.Task;
import com.example.todo.model.User;
import com.example.todo.service.TaskService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/tasks")
public class TaskListServlet extends HttpServlet {

    private final TaskService taskService = TaskService.getINSTANCE();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);

        User currentUser = (User) session.getAttribute("currentUser");

        List<Task> taskForUser = taskService.getTaskForUser(currentUser.getId());

        String search = req.getParameter("search");

        if (search != null && !search.trim().isEmpty()) {
            String lowerCase = search.toLowerCase().trim();
            taskForUser = taskForUser.stream()
                    .filter(task -> task.getTitle() != null && task.getTitle().toLowerCase().contains(lowerCase)).toList();
        }

        req.setAttribute("tasks", taskForUser);
        req.getRequestDispatcher("/WEB-INF/views/tasks.jsp").forward(req, resp);

    }

}
