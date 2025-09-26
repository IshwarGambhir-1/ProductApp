package com.yash.productapp.service;

import java.util.List;

import com.yash.productapp.model.User;

public interface UserService {
	void addUser(User user);
	User getUser(Long id);
	List<User> listUsers();
	void updateUser(User user);
	void removeUser(Long id);
}
