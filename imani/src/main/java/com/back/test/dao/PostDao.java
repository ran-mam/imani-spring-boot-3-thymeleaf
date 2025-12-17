package com.back.test.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.back.test.modal.Post;
import com.back.test.modal.PostType;

public interface PostDao extends JpaRepository<Post, Long> {
    Page<Post>findAllByPostType(PostType postType, Pageable pageable);
}
