package com.back.test.dto;

import org.springframework.data.domain.Page;

import com.back.test.modal.PostType;

import lombok.Data;

@Data
public class PostTypeDto {
    private Long id;
    private String name;
    private String descritpion;
    private String backgroundColor;
    private String backgroundImage;
    private String textColor;
    private String iconName;
    private String iconClass;
    private String iconType;
    private boolean acceuil;
    private Page<PostDto> posts;

    public PostTypeDto(PostType postType, Page<PostDto> posts) {
        this.id = postType.getId();
        this.name = postType.getName();
        this.descritpion = postType.getDescription();
        this.backgroundColor = postType.getBackgroundColor();
        this.backgroundImage = postType.getBackgroundImage();
        this.textColor = postType.getTextColor();
        this.iconName = postType.getIconName();
        this.iconClass = postType.getIconClass();
        this.iconType = postType.getIconType();
        this.acceuil = postType.isAcceuil();
        this.posts = posts;
    }

}
