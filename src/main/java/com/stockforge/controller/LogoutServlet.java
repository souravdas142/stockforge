package com.stockforge.controller;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

	private static final Logger logger = LogManager.getLogger(LogoutServlet.class);
	
	private void doServe(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session = req.getSession(false);

		if (session != null) {

			Object user = session.getAttribute("loggedInUser");

			if (user != null) {
				logger.info("User logged out successfully.");
			}

			session.invalidate();
		}

		Cookie cookie = new Cookie("username", "");
		cookie.setMaxAge(0);
		resp.addCookie(cookie);

		resp.sendRedirect("login.jsp");
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		doServe(req,resp);
		
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		doServe(req,resp);
		
	}
}