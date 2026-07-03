package com.stockforge.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.SelectionQuery;

import com.stockforge.config.HibernateConfig;
import com.stockforge.entity.AppUser;
import com.stockforge.exception.DatabaseException;

public class UserDao {

	private static final Logger logger = LogManager.getLogger(UserDao.class);

	public UserDao() {

	}
	
	public boolean persist(AppUser user) {

		SessionFactory sessionFactory = HibernateConfig.getSessionFactory();

		try (Session session = sessionFactory.openSession()) {

			session.beginTransaction();
			session.persist(user);
			session.getTransaction().commit();
			logger.debug("User '{}' persisted successfully.", user.getUsername());

			return true;

		}
		catch (Exception e) {

			logger.error("Unable to persist user '{}'.", user.getUsername(), e);
			throw new DatabaseException("Failed to persist user.", e);
		}
	}
	
	public AppUser findByEmail(String email) {
		
		SessionFactory sessionFactory = HibernateConfig.getSessionFactory();

		try (Session session = sessionFactory.openSession()) {

			String hql = "FROM AppUser WHERE email = :email";
			SelectionQuery<AppUser> query = session.createSelectionQuery(hql, AppUser.class);
			query.setParameter("email", email);
			AppUser user = query.getSingleResultOrNull();
			logger.debug("User lookup completed for email '{}'.", email);
			
			return user;

		} catch (Exception e) {

			logger.error("Unable to retrieve user whose email '{}'.", email, e);
			throw new DatabaseException("Failed to retrieve user.", e);
		}	
	}

	public AppUser findByUsername(String username) {

		SessionFactory sessionFactory = HibernateConfig.getSessionFactory();

		try (Session session = sessionFactory.openSession()) {

			String hql = "FROM AppUser WHERE username = :username";
			SelectionQuery<AppUser> query = session.createSelectionQuery(hql, AppUser.class);
			query.setParameter("username", username);
			AppUser user = query.getSingleResultOrNull();
			logger.debug("User lookup completed for username '{}'.", username);

			return user;

		} catch (Exception e) {

			logger.error("Unable to retrieve user '{}'.", username, e);
			throw new DatabaseException("Failed to retrieve user from database.", e);
		}
	}
}
