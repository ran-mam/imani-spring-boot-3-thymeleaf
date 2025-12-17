package com.back.test.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.back.test.dao.RoleDao;
import com.back.test.modal.Role;
import com.back.test.modal.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RoleService {

	private final RoleDao roleDao;

	public List<Role> getAll() {
		return roleDao.findAll();
	}

	public void create(Role role) {
		roleDao.save(role);
	}

	@Transactional
	public void delete(Long id) {
		// User user = userDao.
		Role role = getById(id);

		for (User user : role.getUsers()) {
			user.getRoles().remove(role);
		}

		roleDao.delete(role);
	}

	@Transactional
	public void update(Long id, Role req) {
		Role role = getById(id);
		role.setName(req.getName());
		roleDao.save(role);
	}

	@Transactional
	public Role getById(Long id) {
		return roleDao.findById(id).orElseThrow(
				() -> new RuntimeException("Role not found with id : " + id));
	}
}
