package com.back.test.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.back.test.modal.Role;

public interface RoleDao extends JpaRepository<Role, Long> {
    Role findByName(String name);

    @Query("SELECT r FROM Role r")
    List<Role>findAllByUserNoRole();

}
