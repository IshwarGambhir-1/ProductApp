package com.yash.productapp.serviceimpl;

import org.springframework.transaction.annotation.Transactional;

import com.yash.productapp.dao.CategoryDao;
import com.yash.productapp.model.Category;
import com.yash.productapp.service.CategoryService;

import java.util.List;

public class CategoryServiceImpl implements CategoryService {
  private CategoryDao categoryDao;

  public void setCategoryDao(CategoryDao categoryDao) {
    this.categoryDao = categoryDao;
  }

  @Transactional
  public void addCategory(Category category) {
    categoryDao.save(category);
  }

  public Category getCategory(Long id) {
    return categoryDao.findById(id);
  }

  public List<Category> listCategories() {
    return categoryDao.findAll();
  }

  @Transactional
  public void updateCategory(Category category) {
    categoryDao.update(category);
  }

  @Transactional
  public void removeCategory(Long id) {
    categoryDao.delete(id);
  }
}
