package com.stockforge.controller;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.stockforge.exception.BusinessException;
import com.stockforge.exception.DatabaseException;
import com.stockforge.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegistrationServlet extends HttpServlet {

	private static final Logger logger = LogManager.getLogger(RegistrationServlet.class);

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String userName = req.getParameter("username");
		String password = req.getParameter("password");
		String firstName = req.getParameter("firstname");
		String lastName = req.getParameter("lastname");
		String email = req.getParameter("email");
		String phone = req.getParameter("phone");
		String roleId = req.getParameter("role");
		boolean active = req.getParameter("active") != null;

		if (userName == null || userName.isBlank() ||
			password == null || password.isBlank() ||
			firstName == null || firstName.isBlank() ||
			lastName == null || lastName.isBlank() ||
			email == null || email.isBlank() ||
			phone == null || phone.isBlank() ||
			roleId == null || roleId.isBlank()) {

			req.setAttribute("errorMessage", "All fields are required.");
			req.getRequestDispatcher("registration.jsp").forward(req, resp);
			return;
		}

		int role = Integer.parseInt(roleId);
		UserService userService = new UserService();

		try {

			userService.registerUser(userName, password, firstName,	lastName, email, phone,	role, active);

			logger.info("User '{}' registered successfully.", userName);

			resp.sendRedirect("login.jsp");

		}
		catch (BusinessException e) {

			logger.warn("Registration failed for username '{}'.", userName);
			req.setAttribute("errorMessage", e.getMessage());
			req.getRequestDispatcher("registration.jsp").forward(req, resp);

		}
		catch (DatabaseException e) {

			logger.error("Database error while registering '{}'.", userName, e);
			req.setAttribute("errorMessage", "Unable to register user.");
			req.getRequestDispatcher("registration.jsp").forward(req, resp);

		}
	}
}