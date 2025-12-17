package com.back.test.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.back.test.modal.Theme;

public interface ThemeDao extends JpaRepository<Theme, Long> {
    Optional<Theme> findByActive(boolean active);
}
