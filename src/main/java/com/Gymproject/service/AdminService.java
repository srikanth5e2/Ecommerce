package com.Gymproject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Gymproject.entity.Admin;
import com.Gymproject.repository.AdminRepository;

@Service
public class AdminService {
	@Autowired
	private AdminRepository arepo;
	
	public void save(Admin a) {
		arepo.save(a);
	}
	public List<Admin> fetchall() {
		return arepo.findAll();
	}
}
