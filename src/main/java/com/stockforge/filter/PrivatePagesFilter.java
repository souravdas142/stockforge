package com.stockforge.filter;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.stockforge.entity.AppUser;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter(urlPatterns = {
		"/products.jsp",
		"/suppliers.jsp",
		"/inventory.jsp",
		"/purchase-order.jsp",
		"/welcome.jsp"
})
public class PrivatePagesFilter implements Filter {

	private static final Logger logger = LogManager.getLogger(PrivatePagesFilter.class);

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

		HttpServletRequest req = (HttpServletRequest) request;
		HttpServletResponse resp = (HttpServletResponse) response;

		// Don't create a new session
		HttpSession session = req.getSession(false);

		if (session == null) {

			logger.warn("Access denied. No active session.");

			resp.sendRedirect("login.jsp");
			return;
		}

		AppUser user = (AppUser) session.getAttribute("loggedInUser");

		if (user == null) {

			logger.warn("Access denied. User is not authenticated.");

			resp.sendRedirect("login.jsp");
			return;
		}

		logger.info("Authenticated request by '{}'.", user.getUsername());

		chain.doFilter(request, response);
	}
}