package com.back.test.controller.admin;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.back.test.service.PrivillegeService;
import com.back.test.service.RoleService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin")
public class PrivillegeController {

    private final RoleService roleService;
    private final PrivillegeService privillegeService;

	
	@GetMapping("/privillege")
	public String getPrivillege(Model m) {
		m.addAttribute("roles", roleService.getAll());
		return "adminTemplate/privillege/get";
	}
	
	@GetMapping("/privillege-with")
	public String gPost(Model m,@RequestParam String role) {
		m.addAttribute("param", role);
        m.addAttribute("privillege", privillegeService.getPrivillegeByRole(role));
		return "adminTemplate/privillege/modify";
	}
	
	@PostMapping("/privillege-with")
	public String postPrivillege(Model m,@PathVariable Long id) {
		return "redirect:/privillege/"+id;
	}
}
