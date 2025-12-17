package com.back.test.dto;

import java.util.List;

import com.back.test.modal.Post;

public record PagePostTypeDto<T>(
        List<T> contentPostTypes,
        int pageNumberPostTypes,
        int pageSizePostTypes,
        long totalElementsPostTypes,
        int totalPagesPostTypes,
        boolean lastPostTypes,
        PagePostDto<Post>posts) {
}
