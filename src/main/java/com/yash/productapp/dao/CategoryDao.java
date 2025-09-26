package com.yash.productapp.dao;

import java.util.List;

import com.yash.productapp.model.Category;

public interface CategoryDao {
	void save(Category category);
	Category findById(Long id);
	List<Category> findAll();
	void update(Category category);
	void delete(Long id);
}
