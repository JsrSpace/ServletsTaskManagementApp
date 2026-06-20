package com.example.todo.controller;

import com.example.todo.dao.UserDao;
import com.example.todo.model.User;
import com.example.todo.service.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private final UserService service = UserService.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if (username == null || username.isEmpty() && password == null || password.isEmpty()) {
            req.setAttribute("error", "Username and password must not be empty");
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
        }

        try {
            User user = new User(null, username, password);
            service.register(user);
            resp.sendRedirect("login");
        } catch (RuntimeException e) {
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
        }
    }
}
