package com.back.test.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.back.test.modal.Menu;

public interface MenuDao extends JpaRepository<Menu, Long> {


}
