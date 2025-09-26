package com.yash.productapp.dao;

import java.util.List;

import com.yash.productapp.model.User;

public interface UserDao {
	  void save(User user);
	  User findById(Long id);
	  List<User> findAll();
	  void update(User user);
	  void delete(Long id);
	}
