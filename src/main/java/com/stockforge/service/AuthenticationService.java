package com.stockforge.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.password4j.BcryptFunction;
import com.password4j.Password;
import com.stockforge.dao.UserDao;
import com.stockforge.entity.AppUser;
import com.stockforge.exception.AuthenticationException;

public class AuthenticationService {

	private static final Logger logger = LogManager.getLogger(AuthenticationService.class);

	private final UserDao userDao;

	public AuthenticationService() {
		userDao = new UserDao();
	}

	public AppUser authenticate(String username, String password) {

		AppUser user = userDao.findByUsername(username);

		if (user == null) {
			logger.warn("Authentication failed. Username '{}' does not exist.", username);
			throw new AuthenticationException("Invalid username or password.");
		}

		
		
		String retrivedHashedPassword = user.getPasswordHash();
		
		BcryptFunction bcrypt = BcryptFunction.getInstanceFromHash(retrivedHashedPassword);
		Boolean check = Password.check(password,retrivedHashedPassword).with(bcrypt);
		
		if (!check) {
			logger.warn("Authentication failed. Invalid password for username '{}'.", username);
			throw new AuthenticationException("Invalid username or password.");
		}

		if (!user.getIsActive()) {
			logger.warn("Inactive user '{}' attempted to login.", username);
			throw new AuthenticationException("User account is inactive.");
		}

		logger.info("User '{}' authenticated successfully.", username);

		return user;
	}
}