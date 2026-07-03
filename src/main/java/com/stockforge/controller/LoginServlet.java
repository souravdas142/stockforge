package com.stockforge.controller;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.stockforge.entity.AppUser;
import com.stockforge.exception.AuthenticationException;
import com.stockforge.service.AuthenticationService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final Logger logger = LogManager.getLogger(LoginServlet.class);

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String rememberMe = req.getParameter("rememberMe");

        if (username == null || username.isBlank() || password == null || password.isBlank()) {

            req.setAttribute("errorMessage", "Username and Password are required.");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
            return;
        }

        AuthenticationService authService = new AuthenticationService();

        try {

            AppUser user = authService.authenticate(username, password);

            HttpSession session = req.getSession();
            session.setAttribute("loggedInUser", user);

            if (rememberMe != null) {

                Cookie cookie = new Cookie("username", user.getUsername());
                cookie.setMaxAge(7 * 24 * 60 * 60);
                resp.addCookie(cookie);
            }

            logger.info("User '{}' logged in successfully.", user.getUsername());
            resp.sendRedirect("wellcome.jsp");

        }
        catch (AuthenticationException e) {

            logger.warn("Failed login attempt for username '{}'.", username);
            req.setAttribute("errorMessage", e.getMessage());
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        }
    }
}