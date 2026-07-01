package com.stockforge.config;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.stockforge.exception.ConfigurationException;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class ApplicationConfig implements ServletContextListener {

    private static final Logger logger = LogManager.getLogger(ApplicationConfig.class);

    private static final String CONFIG_FILE = "application.properties";

    @Override
    public void contextInitialized(ServletContextEvent sce) {

        ServletContext servletContext = sce.getServletContext();

        
        // Locate configuration file
        URL resourceUrl = ApplicationConfig.class.getClassLoader().getResource(CONFIG_FILE);

        if (resourceUrl == null) {
            throw new ConfigurationException("Unable to locate '" + CONFIG_FILE + "' on the application classpath.");
        }

        logger.info("Application configuration found at: {}", resourceUrl);

       
        // Load properties
        Properties properties = new Properties();

        try (InputStream inputStream = ApplicationConfig.class.getClassLoader()
                .getResourceAsStream(CONFIG_FILE)) {

            if (inputStream == null) {
                throw new ConfigurationException("Unable to open '" + CONFIG_FILE + "' from the application classpath.");
            }

            properties.load(inputStream);

            logger.info("Successfully loaded {}. Total keys: {}",CONFIG_FILE,properties.size());

            logger.debug("Application properties contents: {}", properties);


            // Read configuration
            String appName = properties.getProperty("app.name", "StockForgeDefault");

            Integer sessionTimeout = Integer.parseInt(properties.getProperty("session.timeout", "25"));

            Integer rememberMeDays = Integer.parseInt(properties.getProperty("remember.me.days", "3"));

            // Store inside ServletContext
            servletContext.setAttribute("appName", appName);
            servletContext.setAttribute("sessionTimeout", sessionTimeout);
            servletContext.setAttribute("rememberMeDays", rememberMeDays);

            logger.debug("Application configuration loaded successfully.");
            logger.debug("Application Name    : {}", appName);
            logger.debug("Session Timeout    : {} minutes", sessionTimeout);
            logger.debug("Remember Me Days   : {}", rememberMeDays);

        } catch (IOException e) {

            logger.error("Failed to read application configuration.", e);

            throw new ConfigurationException("Failed to load application configuration.",e);

        } catch (NumberFormatException e) {

            logger.error("Invalid numeric value found in application.properties.", e);

            throw new ConfigurationException("Invalid numeric configuration in application.properties.",e);
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {

        logger.info("Application configuration listener destroyed.");
    }
}