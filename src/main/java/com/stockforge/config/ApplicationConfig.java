package com.stockforge.config;

import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.stockforge.util.FileUtils;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class ApplicationConfig implements ServletContextListener {

	private static final Logger appConfigLog = LogManager.getLogger(ApplicationConfig.class);
	
	@Override
	public void contextInitialized(ServletContextEvent sce) {
		// TODO Auto-generated method stub
		ServletContextListener.super.contextInitialized(sce);
		
		ServletContext sc = sce.getServletContext();
		
		/*
		 * 
		 * File: Application.properties
		 * 
			app.name=StockForge
			session.timeout=30
			remember.me.days=7
		 */
		String path = "/home/sourav/eclipse-workspace/StockForge/src/main/resources";
		String application_properties_config_path = path+"/"+"Application.properties";
		
		FileUtils.getFileProperties(application_properties_config_path);
		
		Map<String,String> config = FileUtils.parseProperties(application_properties_config_path);
		
		String app_name = config.getOrDefault("app.name","StockForgeDefault");
		int session_timeout = Integer.parseInt(config.getOrDefault("session.timeout","25"));
		int remember_me_days = Integer.parseInt(config.getOrDefault("remember.me.days","3"));;
		
		
		
		sc.setAttribute("app_name",app_name);
		sc.setAttribute("session_timeout", session_timeout);
		sc.setAttribute("remember_me_days", remember_me_days);
		
		appConfigLog.debug(app_name);
		appConfigLog.debug(session_timeout);
		appConfigLog.debug(remember_me_days);
		
		
		
	}
}
