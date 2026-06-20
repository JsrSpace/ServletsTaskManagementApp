package com.example.todo.controller;

import com.example.todo.service.TaskService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/complete-task")
public class CompleteTaskServlet extends HttpServlet {

    private final TaskService service = TaskService.getINSTANCE();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Long id = Long.parseLong(req.getParameter("id"));

        service.completeTask(id);

        resp.sendRedirect(req.getContextPath() + "/tasks");

    }
}
