package com.yash.productapp.dao;

import java.util.List;

import com.yash.productapp.model.Product;

public interface ProductDao {
	void save(Product product);
	Product findById(Long id);
	List<Product> findAll();
	void update(Product product);
	void delete(Long id);
}
