package com.back.test.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.back.test.dao.ThemeDao;
import com.back.test.modal.Theme;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ThemeService {

	private final ThemeDao themeDao;

	@Value("${upload.directory}")
	private String uploadDirectory;

	public Theme getActive() {
		return themeDao.findByActive(true).orElse(null);
	}

	@Transactional
	public Theme setActive(Long id, Theme req) {
		Theme theme = getById(id);
		Theme themeActived = getActive();

		if (themeActived != null) {
			themeActived.setActive(false);
			themeDao.save(themeActived);

			theme.setActive(req.isActive());
		} else {
			theme.setActive(req.isActive());
		}

		return themeDao.save(theme);
	}

	public List<Theme> getAll() {
		return themeDao.findAll();
	}

	@Transactional
	public Theme create(Theme req,
			MultipartFile logoFile,
			MultipartFile backgroundImageFile,
			MultipartFile backgroundImageHeaderFile,
			MultipartFile backgroundImageHomeFile) throws IOException {
		Theme theme = new Theme();
		theme.setName(req.getName());
		theme.setDescription(req.getDescription());
		theme.setTitle(req.getTitle());
		theme.setBackgroundColor(req.getBackgroundColor());
		theme.setTextColor(req.getTextColor());
		theme.setButtonColor(req.getButtonColor());
		theme.setTextColorButton(req.getTextColorButton());
		theme.setTextColorHeader(req.getTextColorHeader());
		theme.setBackgroundColorHome(req.getBackgroundColorHome());
		theme.setTitleColorHome(req.getTitleColorHome());
		theme.setActive(false);

		if (!logoFile.isEmpty()) {
			String fileNameOriginal = logoFile.getOriginalFilename();
			String fileName = removeSpaceFileName(fileNameOriginal);
			Path filePath = Paths.get(uploadDirectory + "/theme/", fileName);

			Files.write(filePath, logoFile.getBytes());
			theme.setLogo("/theme/" + fileName);
		}

		if (!backgroundImageFile.isEmpty()) {
			String fileNameOriginal = backgroundImageFile.getOriginalFilename();
			String fileName = removeSpaceFileName(fileNameOriginal);
			Path filePath = Paths.get(uploadDirectory + "/theme/presentation/", fileName);
			Files.write(filePath, backgroundImageFile.getBytes());

			theme.setBackgroundImage("/theme/presentation/" + fileName);
		}

		if (!backgroundImageHeaderFile.isEmpty()) {
			String fileNameOriginal = backgroundImageHeaderFile.getOriginalFilename();
			String fileName = removeSpaceFileName(fileNameOriginal);
			Path filePath = Paths.get(uploadDirectory + "/theme/", fileName);
			Files.write(filePath, backgroundImageHeaderFile.getBytes());

			theme.setBackgroundImageHeader("/theme/" + fileName);
		}

		if (!backgroundImageHomeFile.isEmpty()) {
			String fileNameOriginal = backgroundImageHomeFile.getOriginalFilename();
			String fileName = removeSpaceFileName(fileNameOriginal);
			Path filePath = Paths.get(uploadDirectory + "/theme/", fileName);
			Files.write(filePath, backgroundImageHomeFile.getBytes());

			theme.setBackgroundImageHome("/theme/" + fileName);
		}

		return themeDao.save(theme);
	}

	@Transactional
	public Theme update(Long id,
			Theme req,
			MultipartFile logoFile,
			MultipartFile backgroundImageFile,
			MultipartFile backgroundImageHeaderFile,
			MultipartFile backgroundImageHomeFile) throws IOException {
		Theme theme = getById(id);

		theme.setName(req.getName());
		theme.setDescription(req.getDescription());
		theme.setTitle(req.getTitle());
		theme.setBackgroundColor(req.getBackgroundColor());
		theme.setTextColor(req.getTextColor());
		theme.setButtonColor(req.getButtonColor());
		theme.setTextColorButton(req.getTextColorButton());
		theme.setTextColorHeader(req.getTextColorHeader());
		theme.setBackgroundColorHome(req.getBackgroundColorHome());
		theme.setTitleColorHome(req.getTitleColorHome());
		theme.setActive(false);

		if (!logoFile.isEmpty()) {
			String fileNameOriginal = logoFile.getOriginalFilename();
			String fileName = removeSpaceFileName(fileNameOriginal);
			Path filePath = Paths.get(uploadDirectory + "/theme/", fileName);
			Files.write(filePath, logoFile.getBytes());

			theme.setLogo("/theme/" + fileName);
		} else {
			theme.setLogo(req.getLogo());
		}

		if (!backgroundImageFile.isEmpty()) {
			String fileNameOriginal = backgroundImageFile.getOriginalFilename();
			String fileName = removeSpaceFileName(fileNameOriginal);
			Path filePath = Paths.get(uploadDirectory + "/theme/presentation/", fileName);
			Files.write(filePath, backgroundImageFile.getBytes());

			theme.setBackgroundImage("/theme/presentation/" + fileName);
		} else {
			theme.setBackgroundImage(req.getBackgroundImage());
		}

		if (!backgroundImageHeaderFile.isEmpty()) {
			String fileNameOriginal = backgroundImageHeaderFile.getOriginalFilename();
			String fileName = removeSpaceFileName(fileNameOriginal);
			Path filePath = Paths.get(uploadDirectory + "/theme/", fileName);
			Files.write(filePath, backgroundImageHeaderFile.getBytes());

			theme.setBackgroundImageHeader("/theme/" + fileName);
		} else {
			theme.setBackgroundImageHeader(req.getBackgroundImageHeader());
		}

		if (!backgroundImageHomeFile.isEmpty()) {
			String fileName = backgroundImageHomeFile.getOriginalFilename();
			Path filePath = Paths.get(uploadDirectory + "/theme/", fileName);
			Files.write(filePath, backgroundImageHomeFile.getBytes());

			theme.setBackgroundImageHome("/theme/" + fileName);
		} else {
			theme.setBackgroundImageHome(req.getBackgroundImageHome());
		}

		return themeDao.save(theme);
	}

	@Transactional
	public Theme getById(Long id) {
		return themeDao.findById(id).orElseThrow(
				() -> new RuntimeException("Theme not found"));
	}

	public void delete(Long id) {
		themeDao.deleteById(id);
	}

	private String removeSpaceFileName(String fileName) {
		String tab[] = fileName.split("");
		String res = "";
		for (String s : tab) {
			if (s.equals(" ") || s.equals("-"))
				res += "_";
			else
				res += s;
		}
		return res;
	}

}
