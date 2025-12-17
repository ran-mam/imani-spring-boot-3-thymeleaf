package com.back.test.dto;

import java.util.List;

public record PagePostDto<T>(
        List<T> contentPosts,
        int pageNumberPosts,
        int pageSizePosts,
        long totalElementsPosts,
        int totalPagesPosts,
        boolean lastPosts) {

}
