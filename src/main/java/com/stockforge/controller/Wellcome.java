package com.stockforge.controller;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// As it related to view, so instead of servlet, it should be a jsp page
@Deprecated(forRemoval = true)
@WebServlet(urlPatterns = {"/Wellcome"})
public class Wellcome extends HttpServlet {
	private static final Logger logger = LogManager.getLogger(Wellcome.class);

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
		
		ServletContext servletContext = req.getServletContext();
		
		String appName = (String)servletContext.getAttribute("appName");
		String userName = (String)servletContext.getAttribute("loggedInUser");
		
		logger.info("Wellcome {} to {} ",userName,appName);
		resp.getWriter().println("Wellcome "+userName+" to "+appName);
	}
	
	
}
