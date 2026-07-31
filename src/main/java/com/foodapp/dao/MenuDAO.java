package com.foodapp.dao;

import java.util.List;

import com.foodapp.model.Menu;

public interface MenuDAO
{
	int insertMenu(Menu menu);
	List<Menu> getAllMenu();
	Menu getMenuByMenuID(int Menu_Id);
	Menu getMenuByRestaurantID(int Restaurant_Id);
	int deleteMenuByID(int Menu_Id);
	int updateMenuByID(Menu menu);	

}
