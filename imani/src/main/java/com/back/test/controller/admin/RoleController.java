package com.back.test.controller.admin;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.back.test.modal.Role;
import com.back.test.service.RoleService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class RoleController {

	private final RoleService roleService;

	@GetMapping("/role")
	public String getRole(Model m) {
		m.addAttribute("roles", roleService.getAll());
		return "adminTemplate/role/get";
	}

	@GetMapping("/add-role")
	public String gRole(Model m) {
		m.addAttribute("role", new Role());
		return "adminTemplate/role/add";
	}

	@PostMapping("/add-role")
	public String postRole(@ModelAttribute("role") Role req, RedirectAttributes redirectAttributes) {
		roleService.create(req);
		redirectAttributes.addFlashAttribute("succMsgCreate", "Role ajouté avec succès");
		return "redirect:/admin/add-role";
	}

	@PostMapping("/edit-role/{id}")
	public String update(@PathVariable Long id, Role req, RedirectAttributes redirectAttributes) {
		roleService.update(id,req);
		redirectAttributes.addFlashAttribute("succMsgUpdate", "Role modifié avec succès");
		return "redirect:/admin/role";
	}

	@GetMapping("/delete-role/{id}")
	public String dekete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
		roleService.delete(id);
		redirectAttributes.addFlashAttribute("succMsgDelete", "Role supprimé avec succès");
		return "redirect:/admin/role";
	}
}
