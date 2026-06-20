package com.example.todo.controller;

import com.example.todo.model.User;
import com.example.todo.service.TaskService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/create-task")
public class CreateTaskServlet extends HttpServlet {

    private final TaskService taskService = TaskService.getINSTANCE();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        req.getRequestDispatcher("/WEB-INF/views/create-task.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        User currentUser = (User) session.getAttribute("currentUser");

        String title = req.getParameter("title");
        String description = req.getParameter("description");

        taskService.createTask(title, description, currentUser.getId());

        resp.sendRedirect(req.getContextPath() + "/tasks");
    }
}
