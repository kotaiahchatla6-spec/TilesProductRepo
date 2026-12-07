package com.tiles.ak.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/granite/products")
public class GraniteController implements Product {

	@Override
	public List<Product> getAllProducts() {
		// Implementation for retrieving all products
		return null;
	}

	@Override
	public Product getProductById(Long id) {
		// Implementation for retrieving a product by ID
		return null;
	}

	@Override
	public Product saveProduct(Product product) {
		// Implementation for saving a product
		return null;
	}
	
	@Override
	@GetMapping("/details")
	public String getProductDetails() {
		// Implementation for retrieving product details
		return "granite products";
	}

}
