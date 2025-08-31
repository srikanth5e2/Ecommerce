package com.Gymproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Gymproject.entity.Category;

public interface CategoryRepository extends JpaRepository<Category,Integer>{
	
}
