package com.back.test.service;

import org.springframework.stereotype.Service;

import com.back.test.dao.PrivillegeDao;
import com.back.test.modal.Privillege;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PrivillegeService {
    private final RoleService roleService;
    private final PrivillegeDao privillegeDao;

    public Privillege getPrivillegeByRole(String roleName) {
        return privillegeDao.findByRole_name(roleName);
    }
}
