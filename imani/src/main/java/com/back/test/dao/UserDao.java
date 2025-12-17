package com.back.test.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.back.test.modal.User;

public interface UserDao extends JpaRepository<User, Long> {

    User findByUsername(String email);

    // SELECT u.pseudo,u.first_name,u.last_name,u.email,u.sex FROM user_roles ur
    // INNER JOIN role r ON ur.role_id=r.id INNER JOIN user u ON ur.user_id=u.id
    // WHERE r.name="ADMIN";
    // @Query("SELECT u FROM User u JOIN Role r WHERE r.name=:roleName")
    // List<User> findByExistRoleByName(String roleName);

}
