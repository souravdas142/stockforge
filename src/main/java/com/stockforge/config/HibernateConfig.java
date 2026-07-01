package com.stockforge.config;



import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.HibernateException;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.stockforge.entity.AppUser;
import com.stockforge.entity.AuditLog;
import com.stockforge.entity.Inventory;
import com.stockforge.entity.InventoryAdjustment;
import com.stockforge.entity.Product;
import com.stockforge.entity.PurchaseOrder;
import com.stockforge.entity.PurchaseOrderItem;
import com.stockforge.entity.Role;
import com.stockforge.entity.StorageLocation;
import com.stockforge.entity.Supplier;
import com.stockforge.entity.Warehouse;
import com.stockforge.exception.ConfigurationException;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class HibernateConfig implements ServletContextListener  {
	private static final Logger logger = LogManager.getLogger(HibernateConfig.class);
	private static SessionFactory sf = null;
	
	
	
	@Override
	public void contextInitialized(ServletContextEvent sce)  {
		try {
            SessionFactory scf = getSessionFactory();
            ServletContext servletContext = sce.getServletContext();
            servletContext.setAttribute("sessionFactory", scf);
            logger.info("Hibernate SessionFactory injected into ServletContext successfully.");
        } catch (Exception e) {
            logger.error("Critical: Hibernate SessionFactory initialization failed!", e);
            throw new ConfigurationException("HibernateConfig: "+"Context initialization failed due to Hibernate failure", e);
            
        }
		
	}
	

	@Override
	public void contextDestroyed(ServletContextEvent sce) {
		SessionFactory scf = (SessionFactory)sce.getServletContext().getAttribute("getSessionFactory");
		
		if(scf!=null && scf.isClosed()==false) {
			scf.close();
			logger.debug("Hibernate SessionFactory closed");
		}
		else {
			logger.debug("Hibernate sessionFactory already closed");
		}
	}
	
	public static synchronized void registerEntitiesToHibernate (Configuration config) {
		
		config.addAnnotatedClass(Role.class);
		config.addAnnotatedClass(AppUser.class);
		config.addAnnotatedClass(Supplier.class);
		config.addAnnotatedClass(Product.class);
		config.addAnnotatedClass(Warehouse.class);
		config.addAnnotatedClass(StorageLocation.class);
		config.addAnnotatedClass(Inventory.class);
		config.addAnnotatedClass(PurchaseOrder.class);
		config.addAnnotatedClass(PurchaseOrderItem.class);
		config.addAnnotatedClass(InventoryAdjustment.class);
		config.addAnnotatedClass(AuditLog.class);
		
		
	}
	
	public static synchronized SessionFactory getSessionFactory() {
		
		if(sf==null) {
			try {
				Configuration config = new Configuration().configure();
				
				registerEntitiesToHibernate(config);
				
				sf = config.buildSessionFactory();
				
				logger.debug("Hibernate Initialized successfully");
				
			} catch(HibernateException e) {
				
				logger.error("Failed to initialize Hibernate SessionFactory.", e);
				throw new ConfigurationException("Failed to initialize Hibernate SessionFactory.",e);
			}
		}
		
		return sf;
	}
}
