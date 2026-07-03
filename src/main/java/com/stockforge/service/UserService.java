package com.stockforge.service;

import java.time.LocalDateTime;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.password4j.BcryptFunction;
import com.password4j.Hash;
import com.password4j.Password;
import com.password4j.types.Bcrypt;
import com.stockforge.dao.RoleDao;
import com.stockforge.dao.UserDao;
import com.stockforge.entity.AppUser;
import com.stockforge.entity.Role;
import com.stockforge.exception.BusinessException;
import com.stockforge.exception.DatabaseException;

public class UserService {

	private static final Logger logger = LogManager.getLogger(UserService.class);

	private final UserDao userDao;
	private final RoleDao roleDao;

	public UserService() {

		userDao = new UserDao();
		roleDao = new RoleDao();
	}

	public void registerUser(String userName, String password, String firstName, String lastName, String email, String phone, int roleId, boolean active) {

		AppUser userByUserName = userDao.findByUsername(userName);

		if (userByUserName != null) {

			logger.warn("Username '{}' already exists.", userName);
			throw new BusinessException("Username already exists.");
		}

		AppUser userByEmail = userDao.findByEmail(email);

		if (userByEmail != null) {

			logger.warn("Email '{}' already exists.", email);
			throw new BusinessException("Email already exists.");
		}

		BcryptFunction bcrypt = BcryptFunction.getInstance(Bcrypt.B, 12);
		Hash hashedPassword = Password.hash(password).with(bcrypt);
		String hashedPasswordString = hashedPassword.getResult();
		Role role = roleDao.getRoleByRoleId((long) roleId);

		if (role == null) {

			logger.warn("Role '{}' does not exist.", roleId);
			throw new BusinessException("Invalid role selected.");
		}

		AppUser user = new AppUser();

		user.setUsername(userName);
		user.setPasswordHash(hashedPasswordString);
		user.setFirstName(firstName);
		user.setLastName(lastName);
		user.setEmail(email);
		user.setPhoneNumber(phone);
		user.setRole(role);
		user.setIsActive(active);

		LocalDateTime now = LocalDateTime.now();
		user.setCreatedAt(now);
		user.setUpdatedAt(now);

		boolean saved = userDao.persist(user);

		if (!saved) {

			logger.error("Unable to persist user '{}'.", userName);
			throw new DatabaseException("Unable to register user.");
		}

		logger.info("User '{}' registered successfully.", userName);
	}
}