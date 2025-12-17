package com.back.test.controller.admin;

import java.io.IOException;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.back.test.modal.Theme;
import com.back.test.service.ThemeService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class ThemeController {

	private final ThemeService themeService;

	@GetMapping("/theme")
	public String getTheme(Model m) {
		m.addAttribute("themes", themeService.getAll());
		return "adminTemplate/theme/get";
	}

	@PutMapping("/active-theme/{id}")
	public ResponseEntity<Theme> activeTheme(@PathVariable Long id, @RequestBody Theme theme) {
		return ResponseEntity.ok().body(themeService.setActive(id, theme));
	}

	@GetMapping("/add-theme")
	public String gTheme(Model m) {
		m.addAttribute("theme", new Theme());
		return "adminTemplate/theme/add";
	}

	@PostMapping("/add-theme")
	public String postTheme(@ModelAttribute Theme theme,
			@RequestParam("logoFile") MultipartFile logoFile,
			@RequestParam("backgroundImageFile") MultipartFile backgroundImageFile,
			@RequestParam("backgroundImageHeaderFile") MultipartFile backgroundImageHeaderFile,
			@RequestParam("backgroundImageHomeFile") MultipartFile backgroundImageHomeFile,
			RedirectAttributes redirectAttributes) throws IOException {
		themeService.create(theme, logoFile, backgroundImageFile, backgroundImageHeaderFile, backgroundImageHomeFile);

		redirectAttributes.addFlashAttribute("succMsgCreate", "Thème ajouté avec succès");
		return "redirect:/admin/add-theme";
	}

	@GetMapping("/theme-detail/{id}")
	public String detail(@PathVariable Long id, Model m) {
		m.addAttribute("theme", themeService.getById(id));
		return "adminTemplate/theme/detail";
	}

	@PostMapping("/edit-theme/{id}")
	public String putThume(@PathVariable Long id, @ModelAttribute Theme theme,
			@RequestParam(value = "logoFile", required = false) MultipartFile logoFile,
			@RequestParam(value = "backgroundImageFile", required = false) MultipartFile backgroundImageFile,
			@RequestParam(value = "backgroundImageHeaderFile", required = false) MultipartFile backgroundImageHeaderFile,
			@RequestParam(value = "backgroundImageHomeFile", required = false) MultipartFile backgroundImageHomeFile,
			RedirectAttributes redirectAttributes)
			throws IOException {
		themeService.update(id, theme, logoFile, backgroundImageFile, backgroundImageHeaderFile,
				backgroundImageHomeFile);
		redirectAttributes.addFlashAttribute("succMsgUpdate", "Thème ajouté avec succès");
		return "redirect:/admin/theme-detail/" + id;
	}

	@GetMapping("/delete-theme/{id}")
	public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
		themeService.delete(id);
		redirectAttributes.addFlashAttribute("succMsgDelete", "Thème supprimé avec succès");
		return "redirect:/admin/theme";
	}

}
