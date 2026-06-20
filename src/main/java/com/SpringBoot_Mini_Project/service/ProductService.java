package com.SpringBoot_Mini_Project.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.SpringBoot_Mini_Project.model.Product;
import com.SpringBoot_Mini_Project.repo.ProductRepo;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepo repo;
	
	public List<Product> getproducts() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	public Product getbyId(int id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElse(null);
	}

	public Product addorUpdateproduct(Product product, MultipartFile image) throws IOException {
		// TODO Auto-generated method stub
		product.setImageName(image.getOriginalFilename());
		product.setImageType(image.getContentType());
		product.setImageData(image.getBytes());
		
		return repo.save(product);
		
	}

	public void deleteProduct(int id) {
		// TODO Auto-generated method stub
		repo.deleteById(id);
	}

	public List<Product> searchData(String keyword) {
		// TODO Auto-generated method stub
		return repo.searchData(keyword);
	}
	

	
}
