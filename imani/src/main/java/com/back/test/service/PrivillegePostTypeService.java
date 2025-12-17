package com.back.test.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.back.test.dao.PostTypeDao;
import com.back.test.dao.PrivillegePostTypeDao;
import com.back.test.dao.RoleDao;
import com.back.test.modal.PrivillegePostType;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PrivillegePostTypeService {

	private final PrivillegePostTypeDao privillegePostTypeDao;
	
	private final RoleDao roleDao;
	
	private final PostTypeDao postTypeDao;
	
	public List<PrivillegePostType>getAll() {
		return privillegePostTypeDao.findAll();
	}
}
