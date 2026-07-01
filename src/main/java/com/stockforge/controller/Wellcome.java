package com.stockforge.controller;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/Wellcome"})
public class Wellcome extends HttpServlet {
	private static final Logger wlogger = LogManager.getLogger(Wellcome.class);

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
		wlogger.info("Wellcome to my app ");
		resp.getWriter().println("Wellcome to my app");
	}
	
	
}
