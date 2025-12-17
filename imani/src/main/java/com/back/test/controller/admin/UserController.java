package com.back.test.controller.admin;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.back.test.modal.User;
import com.back.test.service.RoleService;
import com.back.test.service.UserService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class UserController {

	private final UserService userService;
	private final RoleService roleService;

	@GetMapping("/user")
	public String getUser(Model m, @RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {
		Page<User> users = userService.getAllPaginate(page, size);
		m.addAttribute("users", users);
		m.addAttribute("currentPage", page);
		m.addAttribute("totalPages", users.getTotalPages());
		m.addAttribute("pageNumbers", getPageNumbers(page, users.getTotalPages()));
		return "adminTemplate/user/get";
	}

	@GetMapping("/modify-user/{id}")
	public String gUser(Model m, @PathVariable Long id) {
		m.addAttribute("user", userService.getById(id));
		m.addAttribute("roles", roleService.getAll());
		return "adminTemplate/user/modify";
	}

	@PostMapping("/modify-user/{id}")
	public String putUser(
			@PathVariable Long id,
			@RequestParam("roleName") String roleName,
			RedirectAttributes redirectAttributes) {
		boolean isRemoved = userService.modify(id, roleName);
		if (isRemoved)
			redirectAttributes.addFlashAttribute("succMsgUpdate", "Role " + roleName + " est supprimé");
		else
			redirectAttributes.addFlashAttribute("succMsgUpdate", "Role " + roleName + " est ajouté");

		return "redirect:/admin/modify-user/" + id;
	}

	@GetMapping("/profile/{id}")
	public String getProfile(Model m, @PathVariable Long id) {
		m.addAttribute("user", userService.getById(id));
		return "profile";
	}
	

	@PostMapping("/update-profile/{id}")
	public String updateProfile(
			@PathVariable Long id,
			@ModelAttribute User req,
			@RequestParam(value = "imgAvatar", required = false) MultipartFile imgFile,
			RedirectAttributes redirectAttributes) {
		userService.updateProfile(id,req,imgFile);
		redirectAttributes.addFlashAttribute("succMsgUpdate", "Profile est modifié");

		return "redirect:/admin/profile/" + id;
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
