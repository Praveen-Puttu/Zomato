package com.foodapp.model;

public class Menu
{
	private int Menu_Id;
	private int Restaurant_Id;
	private String Item_Name;
	private String Description;
	private double Price;
	private boolean Is_Available;
	private String ImgPath;
	
	
	
	
	public Menu() {
		super();
	}


	public Menu(int menu_Id, int restaurant_Id, String item_Name, String description, double price,
			boolean is_Available, String imgPath) {
		super();
		Menu_Id = menu_Id;
		Restaurant_Id = restaurant_Id;
		Item_Name = item_Name;
		Description = description;
		Price = price;
		Is_Available = is_Available;
		ImgPath = imgPath;
	}


	public Menu(String item_Name, String description, double price, boolean is_Available, String imgPath) {
		super();
		Item_Name = item_Name;
		Description = description;
		Price = price;
		Is_Available = is_Available;
		ImgPath = imgPath;
	}


	public Menu(int menu_Id) {
		super();
		Menu_Id = menu_Id;
	}


	public int getMenu_Id() {
		return Menu_Id;
	}


	public void setMenu_Id(int menu_Id) {
		Menu_Id = menu_Id;
	}


	public int getRestaurant_Id() {
		return Restaurant_Id;
	}


	public void setRestaurant_Id(int restaurant_Id) {
		Restaurant_Id = restaurant_Id;
	}


	public String getItem_Name() {
		return Item_Name;
	}


	public void setItem_Name(String item_Name) {
		Item_Name = item_Name;
	}


	public String getDescription() {
		return Description;
	}


	public void setDescription(String description) {
		Description = description;
	}


	public double getPrice() {
		return Price;
	}


	public void setPrice(double price) {
		Price = price;
	}


	public boolean isIs_Available() {
		return Is_Available;
	}


	public void setIs_Available(boolean is_Available) {
		Is_Available = is_Available;
	}


	public String getImgPath() {
		return ImgPath;
	}


	public void setImgPath(String imgPath) {
		ImgPath = imgPath;
	}


		
	

}
