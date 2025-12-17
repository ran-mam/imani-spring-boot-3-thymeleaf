package com.back.test.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.back.test.dao.PostDao;
import com.back.test.modal.Media;
import com.back.test.modal.Post;
import com.back.test.modal.PostType;
import com.back.test.modal.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PostService {

	private final PostDao postDao;

	private final MediaService mediaService;

	private final PostTypeService postTypeService;

	private final UserService userService;

	public Page<Post> findAllPaginate(int page, int size) {
		Pageable pageable = PageRequest.of(page, size);
		return postDao.findAll(pageable);
	}

	public Post create(Post postReq, Long mediaId, Long postTypeId, Long userId) {
		Post post = new Post();

		Media media = mediaService.getById(mediaId);
		post.setMedia(media);

		PostType postType = postTypeService.getById(postTypeId);
		post.setPostType(postType);

		User user = userService.getById(userId);
		post.setUser(user);

		post.setTitle(postReq.getTitle());
		post.setContent(postReq.getContent());
		post.setSummary(postReq.getSummary());

		return postDao.save(post);
	}

	@Transactional
	public Post update(Long id, Post postReq, Long mediaId, Long postTypeId, Long userId) {
		Post post = getById(id);

		Media media = mediaService.getById(mediaId);
		post.setMedia(media);

		PostType postType = postTypeService.getById(postTypeId);
		post.setPostType(postType);

		User user = userService.getById(userId);
		post.setUser(user);

		post.setTitle(postReq.getTitle());
		post.setContent(postReq.getContent());
		post.setSummary(postReq.getSummary());

		return postDao.save(post);
	}

	@Transactional
	public Post getById(Long id) {
		return postDao.findById(id).orElseThrow(
				() -> new RuntimeException("Post not found"));
	}

	public void delete(Long id) {
		postDao.deleteById(id);
	}

}
