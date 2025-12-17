package com.back.test.dto;

import com.back.test.modal.Media;
import com.back.test.modal.Post;
import com.back.test.modal.PostType;
import com.back.test.modal.User;

import lombok.Data;

@Data
public class PostDto {
    private Long id;
    private String title;
    private String summary;
    private String content;
    private User user;
    private PostType postType;
    private Media media;

    public PostDto(Post post) {
        this.id = post.getId();
        this.title = post.getTitle();
        this.summary = post.getSummary();
        this.content = post.getContent();
        this.user = post.getUser();
        this.postType = post.getPostType();
        this.media = post.getMedia();
    }
}
