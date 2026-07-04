package com.stockforge.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.SelectionQuery;

import com.stockforge.config.HibernateConfig;
import com.stockforge.entity.Product;
import com.stockforge.exception.DatabaseException;

public class ProductDao {

	private static final Logger logger = LogManager.getLogger(ProductDao.class);


	public ProductDao() {

	}

	public Product findByProductNameAndSupplier(String productName, Long supplierId) {

		SessionFactory sessionFactory = HibernateConfig.getSessionFactory();

		try (Session session = sessionFactory.openSession()) {

			String hql = "FROM Product WHERE productName = :productName AND supplier.supplierId = :supplierId";

			SelectionQuery<Product> query = session.createSelectionQuery(hql, Product.class);

			query.setParameter("productName", productName);
			query.setParameter("supplierId", supplierId);

			Product product = query.getSingleResultOrNull();

			logger.debug("Product lookup completed for '{}' and supplier '{}'.", productName, supplierId);

			return product;

		}
		catch (Exception e) {

			logger.error("Unable to retrieve product '{}' for supplier '{}'.", productName, supplierId, e);

			throw new DatabaseException("Unable to retrieve product.", e);
		}
	}

	public boolean persist(Product product) {

		SessionFactory sessionFactory = HibernateConfig.getSessionFactory();

		try (Session session = sessionFactory.openSession()) {

			session.beginTransaction();

			session.persist(product);

			session.getTransaction().commit();

			logger.debug("Product '{}' persisted successfully.", product.getProductName());

			return true;

		}
		catch (Exception e) {

			logger.error("Unable to persist product '{}'.", product.getProductName(), e);

			throw new DatabaseException("Unable to persist product.", e);
		}
	}
}