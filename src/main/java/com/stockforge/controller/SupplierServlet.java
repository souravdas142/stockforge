package com.stockforge.controller;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.stockforge.exception.BusinessException;
import com.stockforge.exception.DatabaseException;
import com.stockforge.service.SupplierService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/supplier")
public class SupplierServlet extends HttpServlet {

	private static final Logger logger = LogManager.getLogger(SupplierServlet.class);

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String supplierCode = req.getParameter("supplierCode");
		String supplierName = req.getParameter("supplierName");
		String contactPerson = req.getParameter("contactPerson");
		String email = req.getParameter("email");
		String phone = req.getParameter("phone");
		String address = req.getParameter("address");
		boolean active = req.getParameter("active") != null;

		if (supplierCode == null || supplierCode.isBlank() ||
			supplierName == null || supplierName.isBlank() ||
			contactPerson == null || contactPerson.isBlank() ||
			email == null || email.isBlank() ||
			phone == null || phone.isBlank() ||
			address == null || address.isBlank()) {

			logger.warn("Supplier registration validation failed.");
			req.setAttribute("errorMessage", "All fields are required.");
			req.getRequestDispatcher("supplier.jsp").forward(req, resp);

			return;
		}

		SupplierService supplierService = new SupplierService();

		try {

			supplierService.registerSupplier(supplierCode, supplierName, contactPerson, email, phone, address, active);
			logger.info("Supplier '{}' registered successfully.", supplierName);
			resp.sendRedirect("supplier.jsp");
		}
		catch (BusinessException e) {

			logger.warn("Registration failed for supplier '{}'.", supplierName);
			req.setAttribute("errorMessage", e.getMessage());
			req.getRequestDispatcher("supplier.jsp").forward(req, resp);
		}
		catch (DatabaseException e) {

			logger.error("Database error while registering supplier '{}'.",supplierName,e);
			req.setAttribute("errorMessage", "Unable to register supplier.");
			req.getRequestDispatcher("supplier.jsp").forward(req, resp);
		}
	}
}