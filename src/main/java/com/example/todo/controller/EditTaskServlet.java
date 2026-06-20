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
import java.util.Optional;

@WebServlet("/edit-task")
public class EditTaskServlet extends HttpServlet {

    private final TaskService taskService = TaskService.getINSTANCE();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long id = Long.parseLong(req.getParameter("id"));

        Optional<Task> taskById = taskService.getTaskById(id);

        if (taskById.isPresent()) {
            req.setAttribute("task", taskById.get());
            req.getRequestDispatcher("/WEB-INF/views/edit-task.jsp").forward(req,resp);
        }else {
            resp.sendRedirect(req.getContextPath() + "/tasks");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        User currentUser = (User) session.getAttribute("currentUser");

        Long id = Long.parseLong(req.getParameter("id"));
        String title = req.getParameter("title");
        String description = req.getParameter("description");
        Boolean completed = Boolean.valueOf(req.getParameter("completed"));

        Task updatetask = new Task(id, title, description, completed, currentUser.getId());
        taskService.updateTask(updatetask);

        resp.sendRedirect(req.getContextPath() + "/tasks");
    }
}
