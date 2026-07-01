package com.stockforge.listener;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class Initializer implements ServletContextListener {
	private static final Logger logger = LogManager.getLogger(Initializer.class);
	
	@Override
	public void contextInitialized(ServletContextEvent sce) {
		ServletContext servletContext = sce.getServletContext();
		logger.info("Initializing the app");
		
		servletContext.setAttribute("logger", logger);
	}
}
