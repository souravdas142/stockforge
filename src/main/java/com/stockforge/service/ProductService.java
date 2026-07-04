package com.stockforge.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.stockforge.dao.ProductDao;
import com.stockforge.dao.SupplierDao;
import com.stockforge.entity.Product;
import com.stockforge.entity.Supplier;
import com.stockforge.exception.BusinessException;
import com.stockforge.exception.DatabaseException;

public class ProductService {

	private static final Logger logger = LogManager.getLogger(ProductService.class);

	

	public ProductService() {

		
	}

	public void persistProduct(String productName,  String productBrand, Long supplierId, String sku, String categoryName, String unitsName, String purchasePrice, String description) {

		ProductDao productDao = new ProductDao();
		SupplierDao supplierDao = new SupplierDao();
		
		Supplier supplier = supplierDao.findById(supplierId);

		if (supplier == null) {

			logger.warn("Supplier '{}' does not exist.", supplierId);

			throw new BusinessException("Invalid supplier selected.");
		}

		Product duplicateProduct = productDao.findByProductNameAndSupplier(productName, supplierId);

		if (duplicateProduct != null) {

			logger.warn("Duplicate product '{}' for supplier '{}'.", productName, supplier.getSupplierName());

			throw new BusinessException("Product already exists for the selected supplier.");
		}

		Product product = new Product();

		product.setProductName(productName.trim());
		product.setBrand(productBrand.trim());
		product.setCategoryName(categoryName.trim());
		product.setSku(sku.trim().toUpperCase());
		product.setUnit(unitsName.trim());
		product.setDescription(description.trim());
		product.setPurchasePrice(new BigDecimal(purchasePrice));

		product.setSupplier(supplier);

		LocalDateTime now = LocalDateTime.now();

		product.setCreatedAt(now);
		product.setUpdatedAt(now);

		boolean status = productDao.persist(product);

		if (!status) {

			logger.error("Unable to persist product '{}'.", productName);
			throw new DatabaseException("Unable to persist product.");
		}

		logger.info("Product '{}' registered successfully.", productName);
	}
}