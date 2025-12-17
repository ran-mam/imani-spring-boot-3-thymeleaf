package com.back.test.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.back.test.dao.MediaDao;
import com.back.test.modal.Media;
import com.back.test.modal.MediaType;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MediaService {

    private final MediaDao mediaDao;

    @Value("${upload.directory}")
    private String uploadDirectory;

    public List<Media> getAll() {
        return mediaDao.findAll();
    }

    public Page<Media> getAllByMediaTypeImage(int page, int size) {
        return mediaDao.findAllByMediaTypeImage(PageRequest.of(page, size));
    }

    public Page<Media> getAllByMediaTypeAudio(int page, int size) {
        return mediaDao.findAllByMediaTypeAudio(PageRequest.of(page, size));
    }

    public Page<Media> getAllByMediaTypeVideo(int page, int size) {
        return mediaDao.findAllByMediaTypeVideo(PageRequest.of(page, size));
    }

    @SuppressWarnings("null")
    @Transactional
    public Media create(Media req, MultipartFile file, MultipartFile vignette) throws IOException {
        Media media = new Media();

        if (file.isEmpty()) {
            media.setUrl(req.getUrl());
        } else {
            // Validate the file extension
            String fileNameClean = StringUtils.cleanPath(file.getOriginalFilename());
            String fileExtension = getFileExtension(fileNameClean).toLowerCase();
            // extesion name of files
            String[] extensionImage = { "jpeg", "jpg", "png", "gif", "bmp", "jfif", "webp", "tif" };
            String[] extensionAudio = { "mp3", "mpeg", "mpga", "m4p", "m4a", "m4b", "m4r", "aac", "ogg", "oga", "wav" };
            String[] extensionVideo = { "mp4", "m4v", "mov" };

            // checking extesion name
            boolean isImage = Arrays.stream(extensionImage)
                    .anyMatch(extension -> extension.equals(fileExtension));
            boolean isAudio = Arrays.stream(extensionAudio)
                    .anyMatch(extension -> extension.equals(fileExtension));
            boolean isVideo = Arrays.stream(extensionVideo)
                    .anyMatch(extension -> extension.equals(fileExtension));

            if (isImage) {
                createFileAndSetUrl(media, file, "/media/vignette/");
                media.setMediaType(MediaType.IMAGE);
            } else if (isAudio) {
                createFileAndSetUrl(media, file, "/media/audio/");
                media.setMediaType(MediaType.AUDIO);
            } else if (isVideo) {
                createFileAndSetUrl(media, file, "/media/video/");
                media.setMediaType(MediaType.VIDEO);
            }
        }

        if (!vignette.isEmpty()) {
            String fileNameOriginal = vignette.getOriginalFilename();
            String fileName = removeSpaceFileName(fileNameOriginal);
            
            Path filePath = Paths.get(uploadDirectory + "/media/vignette/", fileName);
            Files.write(filePath, vignette.getBytes());

            media.setVignette("/media/vignette/" + fileName);
        }

        media.setName(req.getName());

        return mediaDao.save(media);
    }

    @SuppressWarnings("null")
    @Transactional
    public Media update(Long id, Media req, MultipartFile file, MultipartFile vignette) throws IOException {
        Media media = getById(id);

        if (file.isEmpty()) {
            media.setUrl(req.getUrl());
        } else {
            // Validate the file extension
            String fileNameClean = StringUtils.cleanPath(file.getOriginalFilename());
            String fileExtension = getFileExtension(fileNameClean).toLowerCase();
            // extesion name of files
            String[] extensionImage = { "jpeg", "jpg", "png", "gif", "bmp", "jfif", "webp", "tif" };
            String[] extensionAudio = { "mp3", "mpeg", "mpga", "m4p", "m4a", "m4b", "m4r", "aac", "ogg", "oga", "wav" };
            String[] extensionVideo = { "mp4", "m4v", "mov" };

            // checking extesion name
            boolean isImage = Arrays.stream(extensionImage)
                    .anyMatch(extension -> extension.equals(fileExtension));
            boolean isAudio = Arrays.stream(extensionAudio)
                    .anyMatch(extension -> extension.equals(fileExtension));
            boolean isVideo = Arrays.stream(extensionVideo)
                    .anyMatch(extension -> extension.equals(fileExtension));

            if (isImage) {
                createFileAndSetUrl(media, file, "/media/vignette/");
                media.setMediaType(MediaType.IMAGE);
            } else if (isAudio) {
                createFileAndSetUrl(media, file, "/media/audio/");
                media.setMediaType(MediaType.AUDIO);
            } else if (isVideo) {
                createFileAndSetUrl(media, file, "/media/video/");
                media.setMediaType(MediaType.VIDEO);
            }
        }

        if (vignette.isEmpty()) {
            media.setVignette(req.getVignette());
        } else {
            String fileNameOriginal = vignette.getOriginalFilename();
            String fileName = removeSpaceFileName(fileNameOriginal);

            Path filePath = Paths.get(uploadDirectory + "/media/vignette/", fileName);
            Files.write(filePath, vignette.getBytes());

            media.setVignette("/media/vignette/" + fileName);
        }
        media.setName(req.getName());

        return mediaDao.save(media);
    }

    @Transactional
    public Media getById(Long id) {
        return mediaDao.findById(id).orElseThrow(
                () -> new RuntimeException("Media not found"));
    }

    public void delete(Long id) {
        mediaDao.deleteById(id);
    }

    // Utility method to get the file extension
    private String getFileExtension(String fileName) {
        int dotIndex = fileName.lastIndexOf(".");
        return (dotIndex > 0) ? fileName.substring(dotIndex + 1) : "";
    }

    private void createFileAndSetUrl(Media media, MultipartFile file, String url) throws IOException {
        String fileNameOriginal = file.getOriginalFilename();
        String fileName = removeSpaceFileName(fileNameOriginal);

        Path filePath = Paths.get(uploadDirectory + url, fileName);
        Files.write(filePath, file.getBytes());
        media.setUrl(url + fileName);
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