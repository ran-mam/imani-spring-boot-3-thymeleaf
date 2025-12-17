package com.back.test.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.back.test.modal.Privillege;

public interface PrivillegeDao extends JpaRepository<Privillege, Long> {
    Privillege findByRole_name(String roleName);
}
