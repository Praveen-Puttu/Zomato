package com.foodapp.dao;

import java.util.List;

import com.foodapp.model.Restaurant;

public interface RestaurantDAO
{
int insertRestaurant(Restaurant res);
	
	List<Restaurant> getAllRestaurants();
	
	Restaurant getRestaurantByID(int Restaurant_Id);
	
	int deleteRestaurantByID(int Restaurant_Id);
	
	int updateRestaurantByID(Restaurant res);

}
