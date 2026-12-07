package com.tiles.ak.controller;

import java.util.List;

public interface Product {
	
	List<Product> getAllProducts();

    Product getProductById(Long id);

    Product saveProduct(Product product);
    
    String getProductDetails();

}
