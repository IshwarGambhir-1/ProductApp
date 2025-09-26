package com.yash.productapp.daoimpl;

import com.yash.productapp.dao.UserDao;
import com.yash.productapp.exception.AppException;
import com.yash.productapp.model.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public class UserDaoImpl implements UserDao {
    private SessionFactory sessionFactory;

    public void setSessionFactory(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Transactional
    public void save(User user) {
        sessionFactory.getCurrentSession().save(user);
    }

    public User findById(Long id) {
        Session session = sessionFactory.openSession();
        try {
            User user = session.get(User.class, id);
            if (user == null) throw new AppException("User not found: " + id);
            return user;
        } finally {
            session.close();
        }
    }

    public List<User> findAll() {
        Session session = sessionFactory.openSession();
        try {
            return session.createQuery("from User", User.class).list();
        } finally {
            session.close();
        }
    }

    @Transactional
    public void update(User user) {
        sessionFactory.getCurrentSession().update(user);
    }

    @Transactional
    public void delete(Long id) {
        User user = findById(id); // uses openSession internally
        sessionFactory.getCurrentSession().delete(user);
    }
}
