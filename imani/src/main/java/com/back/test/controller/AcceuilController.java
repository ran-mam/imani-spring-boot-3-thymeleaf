package com.back.test.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.back.test.dto.PostTypeDto;
import com.back.test.modal.PostType;
import com.back.test.service.AuthService;
import com.back.test.service.MenuService;
import com.back.test.service.PostService;
import com.back.test.service.PostTypeService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class AcceuilController {

    private final AuthService authService;
    private final MenuService menuService;
    private final PostTypeService postTypeService;
    private final PostService postService;

    @GetMapping("/home")
    public String home() {
        return "/frontTemplate/home"; // redirect to /home
    }

    @GetMapping("/")
    public String redirectToHome() {
        return "redirect:/home"; // redirect to /home
    }

    @GetMapping("/guess/imani")
    public String getGuess(Model m) {
        if (authService.isLogged())
            return "redirect:/acceuil";
        m.addAttribute("postTypes", postTypeService.getAllByAcceuil());
        m.addAttribute("menus", menuService.getAllMenuNonAcceuil());

        return "/frontTemplate/acceuil";
    }

    @GetMapping("guess/post")
    public String detailPost(Model m, @RequestParam Long detail) {
        if (authService.isLogged())
            return "redirect:/acceuil";

        m.addAttribute("post", postService.getById(detail));

        return "/frontTemplate/postDetail";
    }

    @GetMapping("/acceuil")
    public String getGues(Model m) {
        if (!authService.isLogged())
            return "redirect:/guess/imani";
        m.addAttribute("postTypes", postTypeService.getAllByAcceuil());
        m.addAttribute("menus", menuService.getAllMenuNonAcceuil());
        return "/frontTemplate/acceuil";
    }

    @GetMapping("/getPostType")
    public ResponseEntity<Page<PostTypeDto>> postTypepaginate(
        @RequestParam(value = "pagePosttype",defaultValue = "0") int pagePosttype,
        @RequestParam(value = "sizePosttype",defaultValue = "10") int sizePosttype,
        @RequestParam(value = "pagePost",defaultValue = "0") int pagePost,
        @RequestParam(value = "sizePost",defaultValue = "10") int sizePost) {
        return ResponseEntity.ok(postTypeService.getAllByAcceuilPaginate(pagePosttype, sizePosttype,pagePost,sizePost));
    }

    @GetMapping("/test")
    public ResponseEntity<List<PostType>> test() {
        return ResponseEntity.ok(postTypeService.getAllByAcceuil());
    }
}
