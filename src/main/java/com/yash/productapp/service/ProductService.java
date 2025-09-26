package com.yash.productapp.service;

import java.util.List;

import com.yash.productapp.model.Product;

public interface ProductService {
	void addProduct(Product product, Long categoryId);
	Product getProduct(Long id);
	List<Product> listProducts();
	void updateProduct(Product product);
	void removeProduct(Long id);
}
