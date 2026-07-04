package com.stockforge.service;

import java.time.LocalDateTime;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.stockforge.dao.SupplierDao;
import com.stockforge.entity.Supplier;
import com.stockforge.exception.BusinessException;
import com.stockforge.exception.DatabaseException;

public class SupplierService {

	private static final Logger logger = LogManager.getLogger(SupplierService.class);

	private final SupplierDao supplierDao;

	public SupplierService() {
		supplierDao = new SupplierDao();
	}
	
	public List<Supplier> getAllSuppliers() {

		List<Supplier> supplierList = supplierDao.findAll();

		logger.debug("Retrieved {} suppliers.", supplierList.size());

		return supplierList;
	}

	public void registerSupplier(String supplierCode, String supplierName, String contactPerson, String email, String phone, String address, boolean active) {

		supplierCode = supplierCode.trim().toUpperCase();
		Supplier existingSupplier = supplierDao.findBySupplierCode(supplierCode);

		if (existingSupplier != null) {

			logger.warn("Supplier code '{}' already exists.", supplierCode);
			throw new BusinessException("Supplier code already exists.");
		}

		Supplier supplier = new Supplier();

		supplier.setSupplierCode(supplierCode);
		supplier.setSupplierName(supplierName);
		supplier.setContactPerson(contactPerson);
		supplier.setEmail(email);
		supplier.setPhoneNumber(phone);
		supplier.setAddress(address);
		supplier.setIsActive(active);

		LocalDateTime now = LocalDateTime.now();

		supplier.setCreatedAt(now);
		supplier.setUpdatedAt(now);

		boolean status = supplierDao.persist(supplier);

		if (!status) {

			logger.error("Unable to persist supplier '{}'.", supplierName);

			throw new DatabaseException("Unable to register supplier.");
		}

		logger.info("Supplier '{}' registered successfully.", supplierName);
	}
}