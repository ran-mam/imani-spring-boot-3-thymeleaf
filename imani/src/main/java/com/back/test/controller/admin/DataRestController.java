package com.back.test.controller.admin;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.back.test.dto.MenuDto;
import com.back.test.modal.Media;
import com.back.test.modal.PostType;
import com.back.test.modal.Role;
import com.back.test.modal.User;
import com.back.test.service.MediaService;
import com.back.test.service.MenuService;
import com.back.test.service.PostTypeService;
import com.back.test.service.RoleService;
import com.back.test.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
@CrossOrigin
public class DataRestController {

    private final MenuService menuService;
    private final PostTypeService postTypeService;
    private final UserService userService;
    private final RoleService roleService;
    private final MediaService mediaService;

    @GetMapping("/postType")
    public ResponseEntity<List<PostType>> getAll() {
        return new ResponseEntity<>(postTypeService.getAllByAcceuil(), HttpStatus.OK);
    }

    @GetMapping("/postTypePaginate")
    public ResponseEntity<Page<PostType>> getAllPaginate(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {
        return new ResponseEntity<>(postTypeService.getAllPaginate(page,size), HttpStatus.OK);
    }

    @GetMapping("/menuDto")
    public ResponseEntity<List<MenuDto>> getAllDto() {
        return new ResponseEntity<>(menuService.getAllMenuNonAcceuil(), HttpStatus.OK);
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return new ResponseEntity<>(userService.getById(id), HttpStatus.OK);
    }

    @GetMapping("/user-role")
    public ResponseEntity<List<User>> getAllUserHasRoleWithName(@RequestParam String name) {
        return new ResponseEntity<>(userService.getByHasRoleByName(name), HttpStatus.OK);
    }

    @GetMapping("/role")
    public ResponseEntity<List<Role>> getAllRoles() {
        return new ResponseEntity<>(roleService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/media-image")
    public ResponseEntity<Page<Media>> getAllMediaImage(@RequestParam(defaultValue = "0")int page,@RequestParam(defaultValue = "10") int size) {
        return new ResponseEntity<>(mediaService.getAllByMediaTypeImage(page, size), HttpStatus.OK);
    }
}
