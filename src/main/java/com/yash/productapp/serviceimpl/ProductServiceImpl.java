package com.yash.productapp.serviceimpl;

import org.springframework.transaction.annotation.Transactional;

import com.yash.productapp.dao.CategoryDao;
import com.yash.productapp.dao.ProductDao;
import com.yash.productapp.model.Category;
import com.yash.productapp.model.Product;
import com.yash.productapp.service.ProductService;

import java.util.List;

public class ProductServiceImpl implements ProductService {
  private ProductDao productDao;
  private CategoryDao categoryDao;

  public void setProductDao(ProductDao productDao) {
    this.productDao = productDao;
  }

  public void setCategoryDao(CategoryDao categoryDao) {
    this.categoryDao = categoryDao;
  }

  @Transactional
  public void addProduct(Product product, Long categoryId) {
    Category c = categoryDao.findById(categoryId);
    product.setCategory(c);
    productDao.save(product);
  }

  public Product getProduct(Long id) {
    return productDao.findById(id);
  }

  public List<Product> listProducts() {
    return productDao.findAll();
  }

  @Transactional
  public void updateProduct(Product product) {
    productDao.update(product);
  }

  @Transactional
  public void removeProduct(Long id) {
    productDao.delete(id);
  }
}
