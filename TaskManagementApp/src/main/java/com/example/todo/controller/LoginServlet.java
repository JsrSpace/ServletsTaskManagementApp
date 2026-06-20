package com.example.todo.controller;

import com.example.todo.model.User;
import com.example.todo.service.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Optional;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final UserService service = UserService.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if (username == null || username.isBlank()
                || password == null || password.isBlank()) {

            req.setAttribute("error",
                    "Username and password must not be empty");

            req.getRequestDispatcher("/WEB-INF/views/login.jsp")
                    .forward(req, resp);

            return;
        }

        Optional<User> authUser = service.login(username, password);

        if (authUser.isPresent()) {
            HttpSession session = req.getSession();
            session.setAttribute("currentUser", authUser.get());

            resp.sendRedirect(req.getContextPath() + "/create-task");
        }else {
            req.setAttribute("error", "Invalid username or password");
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
        }
    }
}
