package com.yash.productapp.daoimpl;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.transaction.annotation.Transactional;

import com.yash.productapp.dao.ProductDao;
import com.yash.productapp.exception.AppException;
import com.yash.productapp.model.Product;

import java.util.List;

public class ProductDaoImpl implements ProductDao {
  private SessionFactory sessionFactory;

  public void setSessionFactory(SessionFactory sessionFactory) {
    this.sessionFactory = sessionFactory;
  }

  @Transactional
  public void save(Product product) {
    sessionFactory.getCurrentSession().save(product);
  }

  public Product findById(Long id) {
    Session session = sessionFactory.openSession();
    try {
      Product p = session.get(Product.class, id);
      if (p == null) throw new AppException("Product not found: " + id);
      return p;
    } finally {
      session.close();
    }
  }

  @SuppressWarnings("unchecked")
  public List<Product> findAll() {
	    Session session = sessionFactory.openSession();
	    try {
	        return session.createQuery(
	            "SELECT p FROM Product p JOIN FETCH p.category", Product.class
	        ).list();
	    } finally {
	        session.close();
	    }
	}


  @Transactional
  public void update(Product product) {
    sessionFactory.getCurrentSession().update(product);
  }

  @Transactional
  public void delete(Long id) {
    Product p = findById(id); // uses openSession internally
    sessionFactory.getCurrentSession().delete(p);
  }
}
