package com.back.test.service;

import java.util.List;
import java.util.stream.Collectors;

import com.back.test.dto.MenuDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.back.test.dao.MenuDao;
import com.back.test.dao.PostTypeDao;
import com.back.test.modal.Menu;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MenuService {

	private final MenuDao menuDao;
	private final PostTypeDao postTypeDao;

	public Page<Menu> getAllByPostTypeNonSelected(int page, int size) {
		Pageable pageable = PageRequest.of(page, size);
		return menuDao.findAll(pageable);
	}

	public List<Menu> getAll() {
		return menuDao.findAll();
	}

	@Transactional(readOnly = true)
	public List<MenuDto> getAllMenuNonAcceuil() {
		return menuDao.findAll()
				.stream()
				.filter(menu -> menu.getParentMenu() == null)
				.map(Menu::getDto)
				.collect(Collectors.toList());
	}

	@Transactional
	public void create(Long parentMenuId, Menu req) {
		if (parentMenuId != null) {
			// Menu parentMenu = menuDao.findById(parentMenuId).orElse(null);
			Menu parentMenu = getById(parentMenuId);

			Menu childMenu = new Menu();
			childMenu.setPostType(req.getPostType());
			childMenu.setParentMenu(parentMenu);
			parentMenu.addChildMenu(childMenu);
			menuDao.save(parentMenu);
		} else {
			req.setParentMenu(null);
			req.setPostType(req.getPostType());
			menuDao.save(req);
		}
	}

	public void delete(Long id) {
		menuDao.deleteById(id);
	}

	@Transactional(readOnly = true)
	public Menu getById(Long id) {
		return menuDao.findById(id).orElseThrow(
				() -> new RuntimeException("Menu not found"));
	}

}
