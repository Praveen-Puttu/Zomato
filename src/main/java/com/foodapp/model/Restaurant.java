package com.foodapp.model;

public class Restaurant
{
	private int Restaurant_Id;
	private String Restaurant_Name;
	private String Cuisine_Type;
	private int Delivery_Time;
	private boolean Is_Active;
	private double Ratings;
	private String ImgPath;
	
	public Restaurant(int restaurant_Id, String restaurant_Name, String cuisine_Type, int delivery_Time,
			boolean is_Active, double ratings, String imgPath) {
		super();
		Restaurant_Id = restaurant_Id;
		Restaurant_Name = restaurant_Name;
		Cuisine_Type = cuisine_Type;
		Delivery_Time = delivery_Time;
		Is_Active = is_Active;
		Ratings = ratings;
		ImgPath = imgPath;
	}

	public Restaurant(String restaurant_Name, String cuisine_Type, int delivery_Time, boolean is_Active, double ratings,
			String imgPath) {
		super();
		Restaurant_Name = restaurant_Name;
		Cuisine_Type = cuisine_Type;
		Delivery_Time = delivery_Time;
		Is_Active = is_Active;
		Ratings = ratings;
		ImgPath = imgPath;
	}

	public Restaurant(int restaurant_Id) {
		super();
		Restaurant_Id = restaurant_Id;
	}

	public Restaurant() {
		super();
	}

	public int getRestaurant_Id() {
		return Restaurant_Id;
	}

	public void setRestaurant_Id(int restaurant_Id) {
		Restaurant_Id = restaurant_Id;
	}

	public String getRestaurant_Name() {
		return Restaurant_Name;
	}

	public void setRestaurant_Name(String restaurant_Name) {
		Restaurant_Name = restaurant_Name;
	}

	public String getCuisine_Type() {
		return Cuisine_Type;
	}

	public void setCuisine_Type(String cuisine_Type) {
		Cuisine_Type = cuisine_Type;
	}

	public int getDelivery_Time() {
		return Delivery_Time;
	}

	public void setDelivery_Time(int delivery_Time) {
		Delivery_Time = delivery_Time;
	}

	public boolean isIs_Active() {
		return Is_Active;
	}

	public void setIs_Active(boolean is_Active) {
		Is_Active = is_Active;
	}

	public double getRatings() {
		return Ratings;
	}

	public void setRatings(double ratings) {
		Ratings = ratings;
	}

	public String getImgPath() {
		return ImgPath;
	}

	public void setImgPath(String imgPath) {
		ImgPath = imgPath;
	}
	
	
	

}
