package com.foodapp.dao;

import java.util.List;

import com.foodapp.model.User;

public interface UserDAO
{

	int insertUser(User user);
	
	int updateUserByID(User user);
	
	int deleteUserByID(int userid);
	
	User getUserByID(int userid);
	
	List<User> getAllUser();

}
