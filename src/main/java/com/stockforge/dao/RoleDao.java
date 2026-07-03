package com.stockforge.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.SelectionQuery;

import com.stockforge.config.HibernateConfig;
import com.stockforge.entity.Role;
import com.stockforge.exception.DatabaseException;

public class RoleDao {

	private static final Logger logger = LogManager.getLogger(RoleDao.class);

	public RoleDao() {

	}

	public Role getRoleByRoleId(Long roleId) {

		SessionFactory sessionFactory = HibernateConfig.getSessionFactory();

		try (Session session = sessionFactory.openSession()) {

			String hql = "FROM Role WHERE roleId = :roleId";
			SelectionQuery<Role> query = session.createSelectionQuery(hql, Role.class);
			query.setParameter("roleId", roleId);
			Role role = query.getSingleResultOrNull();

			if (role == null) {

				logger.warn("Role '{}' not found.", roleId);
			}
			else {

				logger.debug("Role '{}' found successfully.", role.getRoleName());
			}

			return role;

		}
		catch (Exception e) {

			logger.error("Unable to retrieve role '{}'.", roleId, e);
			throw new DatabaseException("Failed to retrieve role.", e);
		}
	}
}