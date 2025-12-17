package com.back.test.controller.admin;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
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

import com.back.test.modal.Media;
import com.back.test.modal.PostType;
import com.back.test.service.MediaService;
import com.back.test.service.PostTypeService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class PostTypeController {

	private final PostTypeService postTypeService;
	private final MediaService mediaService;

	@GetMapping("/postType")
	public String getPostType(Model m,
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {
		Page<PostType> postTypes = postTypeService.getAllPaginate(page, size);

		m.addAttribute("postTypes", postTypes);
		m.addAttribute("currentPage", page);
		m.addAttribute("totalPages", postTypes.getTotalPages());
		m.addAttribute("pageNumbers", getPageNumbers(page, postTypes.getTotalPages()));

		return "adminTemplate/postType/get";
	}

	@GetMapping("/media-image-posttype-paginate")
	public ResponseEntity<Page<Media>> paginateMediaImage(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {
		return ResponseEntity.ok(mediaService.getAllByMediaTypeImage(page, size));
	}

	@GetMapping("/add-postType")
	public String gPost(Model m,
			@RequestParam(defaultValue = "0") int pageMedia,
			@RequestParam(defaultValue = "10") int sizeMedia) {
		m.addAttribute("postType", new PostType());
		m.addAttribute("medias", mediaService.getAllByMediaTypeImage(pageMedia, sizeMedia));

		return "adminTemplate/postType/add";
	}

	@PostMapping("/add-postType")
	public String post(@ModelAttribute PostType req, @RequestParam("backgroundImage") String imageMedia,
			RedirectAttributes redirectAttributes) {
		postTypeService.create(req, imageMedia);
		redirectAttributes.addFlashAttribute("succMsgCreate", "Post type ajouté avec succès");
		return "redirect:/admin/add-postType";
	}

	@PostMapping("/edit-postType/{id}")
	public String update(@PathVariable Long id, @ModelAttribute PostType req,
			@RequestParam("backgroundImage") String imageMedia,
			RedirectAttributes redirectAttributes) {
		postTypeService.update(id, req, imageMedia);
		redirectAttributes.addFlashAttribute("succMsgUpdate", "Post type modifié avec succès");
		return "redirect:/admin/postType";
	}

	@GetMapping("/delete-postType/{id}")
	public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
		postTypeService.delete(id);
		redirectAttributes.addFlashAttribute("succMsgDelete", "Post type supprimé avec succès");

		return "redirect:/admin/postType";
	}

	private List<Integer> getPageNumbers(int currentPage, int totalPages) {
		List<Integer> pages = new ArrayList<>();

		if (totalPages <= 7) {
			for (int i = 0; i < totalPages; i++)
				pages.add(i);
		} else {
			if (currentPage > 2) {
				pages.add(0);
				if (currentPage > 3)
					pages.add(-1); // represents ellipsis
			}

			for (int i = currentPage - 1; i <= currentPage + 1; i++) {
				if (i > 0 && i < totalPages - 1)
					pages.add(i);
			}

			if (currentPage < totalPages - 3) {
				pages.add(-2); // represents ellipsis
				pages.add(totalPages - 1);
			} else if (currentPage < totalPages - 1)
				pages.add(totalPages - 1);
		}

		return pages;
	}
}
