package com.back.test.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping
@RequiredArgsConstructor
public class PostDetailController {
    
    @GetMapping("/post-detail/{id}")
    public String getPostDetail(@PathVariable Long id, Model m) {
        return "privateTemplate/postDetail";
    }
}
