package com.yash.productapp.service;

import java.util.List;

import com.yash.productapp.model.Category;

public interface CategoryService {
	void addCategory(Category category);
	Category getCategory(Long id);
	List<Category> listCategories();
	void updateCategory(Category category);
	void removeCategory(Long id);
}
