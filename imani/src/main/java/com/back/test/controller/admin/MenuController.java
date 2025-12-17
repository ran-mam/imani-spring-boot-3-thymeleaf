package com.back.test.controller.admin;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.back.test.dto.MenuDto;
import com.back.test.modal.Menu;
import com.back.test.modal.PostType;
import com.back.test.service.MenuService;
import com.back.test.service.PostTypeService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class MenuController {

	private final MenuService menuService;
	private final PostTypeService postTypeService;

	@GetMapping("/menu")
	public String getMenu(Model m, @RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {
		List<PostType> menusAcceuil = postTypeService.getAllByAcceuil();
		Page<PostType> postTypes = postTypeService.getAllByNonAcceuilAndNonSelectedPaginate(page, size);
		List<PostType> postType_list = postTypeService.getAllByNonAcceuilAndNonSelected();
		List<MenuDto> menus = menuService.getAllMenuNonAcceuil();

		m.addAttribute("postTypes_list", postType_list);
		m.addAttribute("postTypes", postTypes);
		m.addAttribute("currentPage", page);
		m.addAttribute("totalPages", postTypes.getTotalPages());
		m.addAttribute("pageNumbers", getPageNumbers(page, postTypes.getTotalPages()));
		m.addAttribute("menusAcceuil", menusAcceuil);
		m.addAttribute("menus", menus);
		// System.out.println(menus);

		return "adminTemplate/postType/arborescence";
	}

	@GetMapping("/menu/{postTypeId}")
	public ResponseEntity<PostType> findPostTypeById(@PathVariable Long postTypeId) {
		return new ResponseEntity<>(postTypeService.getById(postTypeId), HttpStatus.OK);
	}

	@PostMapping("/menu")
	public String postMenu(@RequestParam(value = "menuParent", required = false) Long parentMenuId,
			@ModelAttribute Menu req, RedirectAttributes redirectAttributes) {
		menuService.create(parentMenuId, req);
		redirectAttributes.addFlashAttribute("succMsgCreate", "Menu ajouté avec succès");
		return "redirect:/admin/menu";
	}

	@GetMapping("/delete-menu/{id}")
	public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
		menuService.delete(id);
		redirectAttributes.addFlashAttribute("succMsgDelete", "Menu supprimé avec succès");
		return "redirect:/admin/menu";
	}

	private List<Integer> getPageNumbers(int currentPage, int totalPages) {
		List<Integer> pages = new ArrayList<>();

		if (totalPages <= 7) {
			for (int i = 0; i < totalPages; i++) {
				pages.add(i);
			}
		} else {
			if (currentPage > 2) {
				pages.add(0);
				if (currentPage > 3) {
					pages.add(-1); // represents ellipsis
				}
			}

			for (int i = currentPage - 1; i <= currentPage + 1; i++) {
				if (i > 0 && i < totalPages - 1) {
					pages.add(i);
				}
			}

			if (currentPage < totalPages - 3) {
				pages.add(-2); // represents ellipsis
				pages.add(totalPages - 1);
			} else if (currentPage < totalPages - 1) {
				pages.add(totalPages - 1);
			}
		}

		return pages;
	}
}
