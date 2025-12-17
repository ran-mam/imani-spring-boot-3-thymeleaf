package com.back.test.service;

import java.security.Principal;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import com.back.test.dao.RoleDao;
import com.back.test.dto.UserReq;
import com.back.test.modal.Role;
import com.back.test.modal.User;

import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

	private final UserService userService;
	private final RoleDao roleDao;

	@PostConstruct
	public void create() {
		Role userRole = roleDao.findByName("USER");
		Role adminRole = roleDao.findByName("ADMIN");

		if (userRole == null) {
			Role role = new Role();
			role.setName("USER");
			roleDao.save(role);
		}

		if (adminRole == null) {
			Role role = new Role();
			role.setName("ADMIN");
			roleDao.save(role);
		}
	}

	@Transactional
	public void register(UserReq req) {
		User user = new User();

		user.setFirstName(req.getFirstName());
		user.setLastName(req.getLastName());
		user.setPassword(new BCryptPasswordEncoder().encode(req.getPassword()));
		user.setPhone(Integer.valueOf(req.getPhone()));
		user.setPseudo(req.getPseudo());
		user.setEnable(true);
		user.setSex(req.getSex());

		// ------checking email if exist--------
		Boolean isEmailExist = userService.getByEmail(req.getEmail()) != null;

		if (!isEmailExist)
			user.setUsername(req.getEmail());
		else
			throw new RuntimeException("Email already exist!");
		// ------checking email if exist--------

		if (req.getConfirmPassword().equals(req.getPassword())) {
			// -------role----------
			Role role = roleDao.findByName("USER");
			user.getRoles().add(role);
			// -------role----------

			userService.add(user);
		}
	}

	public User getUserDetails(Principal p, Model m) {
		if (p != null) {
			String email = p.getName();
			User user = userService.getByEmail(email);
			return user;
		}
		return null;
	}

	public boolean isLogged() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();

		return (auth != null && auth.isAuthenticated()
				&& !(auth.getPrincipal() instanceof String && auth.getPrincipal().equals("anonymousUser"))) ? true
						: false;
	}

	public boolean isAdmin() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		return String.valueOf(auth.getAuthorities()).contains("ADMIN");
	}

	public boolean isUser() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		return String.valueOf(auth.getAuthorities()).contains("USER");
	}
}
