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
import com.back.test.modal.Post;
import com.back.test.service.MediaService;
import com.back.test.service.PostService;
import com.back.test.service.PostTypeService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class PostController {

	private final PostService postService;
	private final MediaService mediaService;
	private final PostTypeService postTypeService;

	// @GetMapping("/post")
	// public String getPost(Model m, HttpServletRequest request,
	// @RequestParam(defaultValue = "0") int page,
	// @RequestParam(defaultValue = "10") int size,
	// @RequestParam(defaultValue = "0") int pageMediaImage,
	// @RequestParam(defaultValue = "10") int sizeMediaImage,
	// @RequestParam(defaultValue = "0") int pageMediaAudio,
	// @RequestParam(defaultValue = "10") int sizeMediaAudio,
	// @RequestParam(defaultValue = "0") int pageMediaVideo,
	// @RequestParam(defaultValue = "10") int sizeMediaVideo) {

	// Page<Post> posts = postService.findAllPaginate(page, size);

	// Page<Media> mediaImages = mediaService.getAllByMediaTypeImage(pageMediaImage,
	// sizeMediaImage);
	// Page<Media> mediaAudios = mediaService.getAllByMediaTypeAudio(pageMediaImage,
	// sizeMediaImage);
	// Page<Media> mediaVideos = mediaService.getAllByMediaTypeVideo(pageMediaImage,
	// sizeMediaImage);

	// m.addAttribute("mediaImages", mediaImages);
	// m.addAttribute("currentPageMediaImage", pageMediaImage);
	// m.addAttribute("totalPagesMediaImage", mediaImages.getTotalPages());
	// m.addAttribute("pageNumbersMediaImage", getPageNumbers(pageMediaImage,
	// mediaImages.getTotalPages()));

	// m.addAttribute("mediaAudios", mediaAudios);
	// m.addAttribute("currentPageMediaAudio", pageMediaAudio);
	// m.addAttribute("totalPagesMediaAudio", mediaAudios.getTotalPages());
	// m.addAttribute("pageNumbersMediaAudio", getPageNumbers(pageMediaAudio,
	// mediaAudios.getTotalPages()));

	// m.addAttribute("mediaVideos", mediaVideos);
	// m.addAttribute("currentPageMediaVideo", pageMediaVideo);
	// m.addAttribute("totalPagesMediaVideo", mediaVideos.getTotalPages());
	// m.addAttribute("pageNumbersMediaVideo", getPageNumbers(pageMediaVideo,
	// mediaVideos.getTotalPages()));

	// m.addAttribute("postTypes", postTypeService.getAll());

	// m.addAttribute("posts", posts);
	// m.addAttribute("currentPage", page);
	// m.addAttribute("totalPages", posts.getTotalPages());
	// m.addAttribute("pageNumbers", getPageNumbers(page, posts.getTotalPages()));
	// return "adminTemplate/post/get";
	// }

	@GetMapping("/post")
	public String getPost(Model m, HttpServletRequest request,
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {

		Page<Post> posts = postService.findAllPaginate(page, size);

		m.addAttribute("postTypes", postTypeService.getAll());
		m.addAttribute("posts", posts);
		m.addAttribute("currentPage", page);
		m.addAttribute("totalPages", posts.getTotalPages());
		m.addAttribute("pageNumbers", getPageNumbers(page, posts.getTotalPages()));
		return "adminTemplate/post/get";
	}

	@GetMapping("/media-image-post-paginate")
	public ResponseEntity<Page<Media>> paginateMediaImage(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {
		return ResponseEntity.ok(mediaService.getAllByMediaTypeImage(page, size));
	}

	@GetMapping("/media-audio-post-paginate")
	public ResponseEntity<Page<Media>> paginateMediaAudio(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {
		return ResponseEntity.ok(mediaService.getAllByMediaTypeAudio(page, size));
	}

	@GetMapping("/media-video-post-paginate")
	public ResponseEntity<Page<Media>> paginateMediaVideo(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {
		return ResponseEntity.ok(mediaService.getAllByMediaTypeVideo(page, size));
	}

	@GetMapping("/add-post")
	public String gPost(Model m,
			@RequestParam(defaultValue = "0") int pageMediaImage,
			@RequestParam(defaultValue = "10") int sizeMediaImage,
			@RequestParam(defaultValue = "0") int pageMediaAudio,
			@RequestParam(defaultValue = "10") int sizeMediaAudio,
			@RequestParam(defaultValue = "0") int pageMediaVideo,
			@RequestParam(defaultValue = "10") int sizeMediaVideo) {
		m.addAttribute("post", new Post());

		Page<Media> mediaImages = mediaService.getAllByMediaTypeImage(pageMediaImage, sizeMediaImage);
		Page<Media> mediaAudios = mediaService.getAllByMediaTypeAudio(pageMediaImage, sizeMediaImage);
		Page<Media> mediaVideos = mediaService.getAllByMediaTypeVideo(pageMediaImage, sizeMediaImage);

		m.addAttribute("mediaImages", mediaImages);
		m.addAttribute("currentPageMediaImage", pageMediaImage);
		m.addAttribute("totalPagesMediaImage", mediaImages.getTotalPages());
		m.addAttribute("pageNumbersMediaImage", getPageNumbers(pageMediaImage, mediaImages.getTotalPages()));

		m.addAttribute("mediaAudios", mediaAudios);
		m.addAttribute("currentPageMediaAudio", pageMediaAudio);
		m.addAttribute("totalPagesMediaAudio", mediaAudios.getTotalPages());
		m.addAttribute("pageNumbersMediaAudio", getPageNumbers(pageMediaAudio, mediaAudios.getTotalPages()));

		m.addAttribute("mediaVideos", mediaVideos);
		m.addAttribute("currentPageMediaVideo", pageMediaVideo);
		m.addAttribute("totalPagesMediaVideo", mediaVideos.getTotalPages());
		m.addAttribute("pageNumbersMediaVideo", getPageNumbers(pageMediaVideo, mediaVideos.getTotalPages()));

		m.addAttribute("postTypes", postTypeService.getAll());

		return "adminTemplate/post/add";
	}

	@PostMapping("/add-post")
	public String post(@ModelAttribute Post post,
			@RequestParam("mediaId") Long mediaId,
			@RequestParam("postTypeId") Long postTypeId,
			@RequestParam("userId") Long userId,
			RedirectAttributes redirectAttributes) {
		postService.create(post, mediaId, postTypeId, userId);
		redirectAttributes.addFlashAttribute("succMsgCreate", "Post ajouté avec succès");
		return "redirect:/admin/add-post";
	}

	@PostMapping("/edit-post/{id}")
	public String update(@PathVariable Long id, Post post,
			@RequestParam("mediaId") Long mediaId,
			@RequestParam("postTypeId") Long postTypeId,
			@RequestParam("userId") Long userId,
			RedirectAttributes redirectAttributes) {

		// String paramPage = path.substring(path.indexOf("page="), path.length() -1);
		// System.out.println(paramPage);
		postService.update(id, post, mediaId, postTypeId, userId);
		redirectAttributes.addFlashAttribute("succMsgUpdate", "Post modifié avec succès");
		return "redirect:/admin/post";
	}

	@GetMapping("/delete-post/{id}")
	public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
		postService.delete(id);
		redirectAttributes.addFlashAttribute("succMsgDelete", "post supprimé avec succès");
		return "redirect:/admin/post";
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
