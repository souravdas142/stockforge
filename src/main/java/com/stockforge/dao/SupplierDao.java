package com.stockforge.dao;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.SelectionQuery;

import com.stockforge.config.HibernateConfig;
import com.stockforge.entity.Supplier;
import com.stockforge.exception.DatabaseException;

public class SupplierDao {

	private static final Logger logger = LogManager.getLogger(SupplierDao.class);

	public SupplierDao() {

	}

	public boolean persist(Supplier supplier) {

		SessionFactory sessionFactory = HibernateConfig.getSessionFactory();

		try (Session session = sessionFactory.openSession()) {

			session.beginTransaction();
			session.persist(supplier);
			session.getTransaction().commit();
			logger.debug("Supplier '{}' persisted successfully.", supplier.getSupplierName());

			return true;

		}
		catch (Exception e) {

			logger.error("Unable to persist supplier '{}'.", supplier.getSupplierName(), e);
			throw new DatabaseException("Unable to persist supplier.", e);
		}
	}

	public Supplier findBySupplierCode(String supplierCode) {
		
		String hql = "FROM Supplier WHERE supplierCode = :supplierCode";

		SessionFactory sessionFactory = HibernateConfig.getSessionFactory();

		try (Session session = sessionFactory.openSession()) {

			SelectionQuery<Supplier> query = session.createSelectionQuery(hql, Supplier.class);
			query.setParameter("supplierCode", supplierCode);
			Supplier supplier = query.getSingleResultOrNull();

			logger.debug("Supplier lookup completed for supplier code '{}'.", supplierCode);
			return supplier;

		}
		catch (Exception e) {

			logger.error("Unable to retrieve supplier '{}'.", supplierCode, e);
			throw new DatabaseException("Unable to retrieve supplier.", e);
		}
	}

	public Supplier findById(Long supplierId) {
		
		String hql= "FROM Supplier WHERE supplierId = :supplierId";
		SessionFactory sessionFactory = HibernateConfig.getSessionFactory();

		try (Session session = sessionFactory.openSession()) {

			SelectionQuery<Supplier> query = session.createSelectionQuery(hql, Supplier.class);
			query.setParameter("supplierId", supplierId);
			Supplier supplier = query.getSingleResultOrNull();
			logger.debug("Supplier lookup completed for supplier id '{}'.", supplierId);
			return supplier;

		}
		catch (Exception e) {

			logger.error("Unable to retrieve supplier id '{}'.", supplierId, e);
			throw new DatabaseException("Unable to retrieve supplier.", e);
		}
	}

	public List<Supplier> findAll() {
		
		String hql = "FROM Supplier";
		SessionFactory sessionFactory = HibernateConfig.getSessionFactory();

		try (Session session = sessionFactory.openSession()) {

			SelectionQuery<Supplier> query = session.createSelectionQuery(hql, Supplier.class);
			List<Supplier> supplierList = query.getResultList();
			logger.debug("Retrieved {} suppliers.", supplierList.size());
			return supplierList;

		}
		catch (Exception e) {

			logger.error("Unable to retrieve supplier list.", e);
			throw new DatabaseException("Unable to retrieve suppliers.", e);
		}
	}
}