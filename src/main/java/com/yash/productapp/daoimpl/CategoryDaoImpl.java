package com.yash.productapp.daoimpl;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.transaction.annotation.Transactional;

import com.yash.productapp.dao.CategoryDao;
import com.yash.productapp.exception.AppException;
import com.yash.productapp.model.Category;

import java.util.List;

public class CategoryDaoImpl implements CategoryDao {
  private SessionFactory sessionFactory;

  public void setSessionFactory(SessionFactory sessionFactory) {
    this.sessionFactory = sessionFactory;
  }

  @Transactional
  public void save(Category category) {
    sessionFactory.getCurrentSession().save(category);
  }

  public Category findById(Long id) {
    Session session = sessionFactory.openSession();
    try {
      Category c = session.get(Category.class, id);
      if (c == null) throw new AppException("Category not found: " + id);
      return c;
    } finally {
      session.close();
    }
  }

  @SuppressWarnings("unchecked")
  public List<Category> findAll() {
    Session session = sessionFactory.openSession();
    try {
      return session.createQuery("from Category").list();
    } finally {
      session.close();
    }
  }

  @Transactional
  public void update(Category category) {
    sessionFactory.getCurrentSession().update(category);
  }

  @Transactional
  public void delete(Long id) {
    Category c = findById(id); // already uses openSession
    sessionFactory.getCurrentSession().delete(c);
  }
}
