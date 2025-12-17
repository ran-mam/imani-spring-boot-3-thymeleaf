package com.back.test.controller.admin;

import java.io.IOException;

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
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.back.test.modal.Media;
import com.back.test.service.MediaService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class MediaController {

	private final MediaService mediaService;

	@GetMapping("/media")
	public String getMedia(Model m) {
		Page<Media> mediaImages = mediaService.getAllByMediaTypeImage(0, 10);
		m.addAttribute("mediaImages", mediaImages);

		Page<Media> mediaAudios = mediaService.getAllByMediaTypeAudio(0, 10);
		m.addAttribute("mediaAudios", mediaAudios);

		Page<Media> mediaVideos = mediaService.getAllByMediaTypeVideo(0, 10);
		m.addAttribute("mediaVideos", mediaVideos);

		return "adminTemplate/media/get";
	}

	@GetMapping("/add-media")
	public String gPostMedia(Model m) {
		m.addAttribute("media", new Media());
		return "adminTemplate/media/add";
	}

	@GetMapping("/media-image-paginate")
	public ResponseEntity<Page<Media>> paginateMediaImage(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {
		return ResponseEntity.ok(mediaService.getAllByMediaTypeImage(page, size));
	}

	@GetMapping("/media-audio-paginate")
	public ResponseEntity<Page<Media>> paginateMediaAudio(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {
		return ResponseEntity.ok(mediaService.getAllByMediaTypeAudio(page, size));
	}

	@GetMapping("/media-video-paginate")
	public ResponseEntity<Page<Media>> paginateMediaVideo(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {
		return ResponseEntity.ok(mediaService.getAllByMediaTypeVideo(page, size));
	}

	@PostMapping("/add-media")
	public String postMedia(@ModelAttribute Media media,
			@RequestParam("urlFile") MultipartFile urlFile,
			@RequestParam("vignetteFile") MultipartFile vignetteFile,
			RedirectAttributes redirectAttributes) throws IOException {
		mediaService.create(media, urlFile, vignetteFile);

		redirectAttributes.addFlashAttribute("succMsgCreate", "Media ajouté avec succès");
		return "redirect:/admin/add-media";
	}

	@PostMapping("/edit-media/{id}")
	public String putMedia(@PathVariable Long id, @ModelAttribute Media media,
			@RequestParam(value = "urlFile", required = false) MultipartFile urlFile,
			@RequestParam(value = "vignetteFile", required = false) MultipartFile vignetteFile,
			RedirectAttributes redirectAttributes) throws IOException {
		mediaService.update(id, media, urlFile, vignetteFile);
		redirectAttributes.addFlashAttribute("succMsgUpdate", "Media modifié avec succès");
		return "redirect:/admin/media";
	}

	@GetMapping("/delete-media/{id}")
	public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
		mediaService.delete(id);
		redirectAttributes.addFlashAttribute("succMsgDelete", "Media supprimé avec succès");

		return "redirect:/admin/media";
	}

	@GetMapping("/media/{id}")
	public ResponseEntity<Media> getById(@PathVariable Long id) {
		return ResponseEntity.ok(mediaService.getById(id));
	}
}
