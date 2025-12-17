package com.back.test.controller.admin;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.back.test.service.PrivillegePostTypeService;
import com.back.test.service.RoleService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class PrivillegePostTypeController {
	
	private final PrivillegePostTypeService privillegePostTypeService;

	private final RoleService roleService;
	

	
	
}
