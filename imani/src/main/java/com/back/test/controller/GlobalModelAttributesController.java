package com.back.test.controller;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.back.test.controller.admin.MediaController;
import com.back.test.controller.admin.MenuController;
import com.back.test.controller.admin.PostController;
import com.back.test.controller.admin.PostTypeController;
import com.back.test.controller.admin.PrivillegeController;
import com.back.test.controller.admin.RoleController;
import com.back.test.controller.admin.ThemeController;
import com.back.test.controller.admin.UserController;
import com.back.test.service.AuthService;
import com.back.test.service.ThemeService;
import com.back.test.service.UserService;

import lombok.RequiredArgsConstructor;

@ControllerAdvice(assignableTypes = {
        MediaController.class,
        MenuController.class,
        PostController.class,
        AuthController.class,
        ProfileController.class,
        PostTypeController.class,
        RoleController.class,
        PrivillegeController.class,
        ThemeController.class,
        UserController.class,
        PostDetailController.class
})
@RequiredArgsConstructor
public class GlobalModelAttributesController {

    private final AuthService authService;
    private final ThemeService themeService;
    private final UserService userService;

    private List<String> urls = new ArrayList<>();

    @ModelAttribute
    public void addCommonAttributes(Principal principal, Model model) {
        if (principal != null) {
            try {
                // Try to get from AuthService (if available)
                model.addAttribute("user", authService.getUserDetails(principal, model));
            } catch (Exception e) {
                // Fallback for controllers using UserService directly
                String email = principal.getName();
                model.addAttribute("user", userService.getByEmail(email));
            }
        }

        model.addAttribute("theme", themeService.getActive());
    }
}