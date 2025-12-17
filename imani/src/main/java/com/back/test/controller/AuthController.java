package com.back.test.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.back.test.dto.UserReq;
import com.back.test.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class AuthController {

	private final AuthService authService;
	
	@GetMapping("/login")
	public String Login() {
		if (authService.isLogged()) {
			if (authService.isAdmin())
				return "redirect:/admin/post";
			return "redirect:/acceuil";
		}

		return "/login";
	}

	@GetMapping("/register")
	public String register(Model model) {
		if (authService.isLogged()) {
			if (authService.isAdmin())
				return "redirect:/admin/post";
			return "redirect:/acceuil";
		}
		model.addAttribute("req", new UserReq());
		return "/register";
	}

	@PostMapping("/register")
	public String postRegister(@Valid @ModelAttribute("req") UserReq req, BindingResult res,
			RedirectAttributes redirectAttributes) {
		if (res.hasErrors())
			return "/register";
		authService.register(req);
		redirectAttributes.addFlashAttribute("succMsg", "Votre compte a crée succès!");
		return "redirect:/register";
	}

}
