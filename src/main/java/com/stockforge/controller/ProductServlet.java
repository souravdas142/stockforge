package com.stockforge.controller;

import java.io.IOException;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.stockforge.entity.Supplier;
import com.stockforge.exception.BusinessException;
import com.stockforge.exception.DatabaseException;
import com.stockforge.service.ProductService;
import com.stockforge.service.SupplierService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/product")
public class ProductServlet extends HttpServlet {

	private static final Logger logger = LogManager.getLogger(ProductServlet.class);

	

	public ProductServlet() {

		
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		SupplierService supplierService =  new SupplierService();
		List<Supplier> supplierList = supplierService.getAllSuppliers();

		req.setAttribute("suppliers", supplierList);
		logger.debug("Loaded {} suppliers.", supplierList.size());

		req.getRequestDispatcher("product.jsp").forward(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		SupplierService supplierService = new SupplierService();
		ProductService productService = new ProductService();
		
		String productName = req.getParameter("productName");
		String productBrand = req.getParameter("productBrand");
		String supplierId = req.getParameter("supplierId");
		String sku = req.getParameter("sku");
		String categoryName = req.getParameter("categoryName");
		String unitsName = req.getParameter("unitsName");
		String purchasePrice = req.getParameter("purchasePrice");
		String description = req.getParameter("description");

		if (productName == null || productName.isBlank() ||
			productBrand == null || productBrand.isBlank() ||
			supplierId == null || supplierId.isBlank() ||
			sku == null || sku.isBlank() ||
			categoryName == null || categoryName.isBlank() ||
			unitsName == null || unitsName.isBlank() ||
			purchasePrice == null || purchasePrice.isBlank() ||
			description == null || description.isBlank()) {

			logger.warn("Product registration validation failed.");

			req.setAttribute("errorMessage", "All fields are required.");

			doGet(req, resp);

			return;
		}

		try {

			productService.persistProduct(productName,productBrand,	Long.parseLong(supplierId), sku, categoryName, unitsName, purchasePrice, description);

			logger.info("Product '{}' registered successfully.",productName);

			req.setAttribute("successMessage", "Product registered successfully.");

		}
		catch (BusinessException e) {

			logger.warn("Unable to register product '{}'.", productName);
			req.setAttribute("errorMessage", e.getMessage());

		}
		catch (DatabaseException e) {

			logger.error("Database error while saving '{}'.", productName, e);
			req.setAttribute("errorMessage", "Unable to save product.");

		}

		doGet(req, resp);
	}
}