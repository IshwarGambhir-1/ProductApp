package com.yash.productapp.serviceimpl;

import org.springframework.transaction.annotation.Transactional;

import com.yash.productapp.dao.UserDao;
import com.yash.productapp.model.User;
import com.yash.productapp.service.UserService;

import java.util.List;

public class UserServiceImpl implements UserService {
  private UserDao userDao;

  public void setUserDao(UserDao userDao) {
    this.userDao = userDao;
  }

  @Transactional
  public void addUser(User user) {
    userDao.save(user);
  }

  public User getUser(Long id) {
    return userDao.findById(id);
  }

  public List<User> listUsers() {
    return userDao.findAll();
  }

  @Transactional
  public void updateUser(User user) {
    userDao.update(user);
  }

  @Transactional
  public void removeUser(Long id) {
    userDao.delete(id);
  }
}
