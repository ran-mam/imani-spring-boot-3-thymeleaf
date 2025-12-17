package com.back.test.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.back.test.dao.RoleDao;
import com.back.test.dao.UserDao;
import com.back.test.modal.Role;
import com.back.test.modal.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

	private final UserDao userDao;
	private final RoleDao roleDao;

	public Page<User> getAllPaginate(int page, int size) {
		Pageable pageable = PageRequest.of(page, size);
		return userDao.findAll(pageable);
	}

	public User add(User user) {
		return userDao.save(user);
	}

	@Transactional
	@SuppressWarnings("null")
	public User updateProfile(Long id, User reqUser, MultipartFile file) {
		User user = getById(id);
		if (!file.isEmpty()) {
			String fileNameClean = StringUtils.cleanPath(file.getOriginalFilename());
			String fileExtension = getFileExtension(fileNameClean).toLowerCase();

			String[] extensionImage = { "jpeg", "jpg", "png" };

			boolean isImage = Arrays.stream(extensionImage)
					.anyMatch(extension -> extension.equals(fileExtension));

			if (isImage) {
				String fileNameOriginal = file.getOriginalFilename();
				String fileName = removeSpaceFileName(fileNameOriginal);
				user.setAvatar(fileName);
			}
		} else {
			user.setAvatar(reqUser.getAvatar());
		}
		user.setFirstName(reqUser.getFirstName());
		user.setLastName(reqUser.getLastName());
		user.setPhone(reqUser.getPhone());
		user.setPseudo(reqUser.getPseudo());

		return user;
	}

	@Transactional
	public boolean modify(Long id, String roleName) {
		boolean isRemoved = false;

		User user = getById(id);

		Role role = roleDao.findByName(roleName);

		for (Role r : user.getRoles()) {
			if (roleName.equals(r.getName())) {
				isRemoved = true;
				user.getRoles().remove(role);
				break;
			}
		}

		if (!isRemoved)
			user.getRoles().add(role);

		// return userDao.save(user);
		return isRemoved;
	}

	public User getById(Long id) {
		return userDao.findById(id).orElseThrow(
				() -> new RuntimeException("User not found with id = " + id));
	}

	public User getByEmail(String email) {
		return userDao.findByUsername(email);
	}

	public List<User> getByHasRoleByName(String roleName) {
		return userDao.findAll();
	}

	// Utility method to get the file extension
	private String getFileExtension(String fileName) {
		int dotIndex = fileName.lastIndexOf(".");
		return (dotIndex > 0) ? fileName.substring(dotIndex + 1) : "";
	}

	private String removeSpaceFileName(String fileName) {
		String tab[] = fileName.split("");
		String res = "";
		for (String s : tab) {
			if (s.equals(" ") || s.equals("-"))
				res += "_";
			else
				res += s;
		}
		return res;
	}
}
