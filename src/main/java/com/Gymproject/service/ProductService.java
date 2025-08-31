package com.Gymproject.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Gymproject.entity.Product;
import com.Gymproject.repository.ProductRepository;
@Service
public class ProductService {
	@Autowired
	private ProductRepository prepo;
	
	public void saveProduct(Product p) {
		prepo.save(p);
	}
	public List<Product> getall(){
		return prepo.findAll();
	}
	public void deletebyId(Long id) {
		prepo.deleteById(id);
	}
	public Optional<Product> fetchbyId(Long id) {
		return prepo.findById(id);
	}
	public List<Product> getproBycatId(int id) {
		return prepo.findAllByCategory_Id(id);
	}
}
