package com.back.test.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.back.test.dao.PostDao;
import com.back.test.dao.PostTypeDao;
import com.back.test.dto.PostDto;
import com.back.test.dto.PostTypeDto;
import com.back.test.modal.Post;
import com.back.test.modal.PostType;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PostTypeService {

	private final PostTypeDao postTypeDao;
	private final PostDao postDao;

	@Value("${upload.directory}")
	private String uploadDirectory;

	public Page<PostType> getAllPaginate(int page, int size) {
		return postTypeDao.findAll(PageRequest.of(page, size));
	}

	public List<PostType> getAllByAcceuil() {
		return postTypeDao.findAllByAcceuilTrue();
	}

	public Page<PostTypeDto> getAllByAcceuilPaginate(int pagePosttype, int sizePosttype, int pagePost,
			int sizePost) {

		Pageable postTypePageable = PageRequest.of(pagePosttype, sizePosttype);
        Page<PostType> postTypes = postTypeDao.findAllByAcceuilTrue(postTypePageable);
		postTypes.getContent().forEach(p -> {
			System.out.println(p.getName());
		});
        List<PostTypeDto> dtos = postTypes.getContent().stream().map(postType -> {
            Page<Post> postsPage = postDao.findAllByPostType(postType, PageRequest.of(pagePost, sizePost));
            Page<PostDto> postDTOPage = postsPage.map(PostDto::new);
            return new PostTypeDto(postType, postDTOPage);
        }).collect(Collectors.toList());

		return new PageImpl<>(dtos, postTypePageable, postTypes.getTotalElements());
	}

	public Page<PostType> getAllByNonAcceuilAndNonSelectedPaginate(int page, int size) {
		return postTypeDao.findAllByNonAcceuiAndNonSelectedPaginate(PageRequest.of(page, size));
	}

	public List<PostType> getAllByNonAcceuilAndNonSelected() {
		return postTypeDao.findAllByNonAcceuiAndNonSelected();
	}

	public List<PostType> getAll() {
		return postTypeDao.findAll();
	}

	@Transactional(readOnly = true)
	public PostType getById(Long id) {
		return postTypeDao.findById(id).orElseThrow(
				() -> new RuntimeException("Post type not found"));
	}

	public void create(PostType req, String imageMedia) {
		PostType postType = new PostType();

		postType.setName(req.getName());
		postType.setDescription(req.getDescription());
		postType.setAcceuil(req.isAcceuil());
		postType.setIconClass(req.getIconClass());
		postType.setIconName(req.getIconName());
		postType.setIconType(req.getIconType());
		postType.setBackgroundColor(req.getBackgroundColor());
		postType.setTextColor(req.getTextColor());
		postType.setBackgroundImage(imageMedia);

		postTypeDao.save(postType);
	}

	@Transactional
	public void update(Long id, PostType req, String imageMedia) {
		PostType postType = getById(id);

		postType.setName(req.getName());
		postType.setDescription(req.getDescription());
		postType.setAcceuil(req.isAcceuil());
		postType.setIconClass(req.getIconClass());
		postType.setIconName(req.getIconName());
		postType.setIconType(req.getIconType());
		postType.setBackgroundColor(req.getBackgroundColor());
		postType.setTextColor(req.getTextColor());
		postType.setBackgroundImage(imageMedia);

		postTypeDao.save(postType);
	}

	public void delete(Long id) {
		postTypeDao.deleteById(id);
	}
}
