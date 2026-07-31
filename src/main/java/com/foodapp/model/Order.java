package com.foodapp.model;

public class Order
{
	private int Order_Id;
	private int User_Id;
	private int Restaurant_Id;
	private double Total_Amount;
	private String Status;
	private String Date;
	private String Payment_Option;
	
	
	public Order() {
		super();
	}


	public Order(int order_Id, int user_Id, int restaurant_Id, double total_Amount, String status, String date,
			String payment_Option) {
		super();
		Order_Id = order_Id;
		User_Id = user_Id;
		Restaurant_Id = restaurant_Id;
		Total_Amount = total_Amount;
		Status = status;
		Date = date;
		Payment_Option = payment_Option;
	}


	public Order(int user_Id, int restaurant_Id, double total_Amount, String status, String date,
			String payment_Option) {
		super();
		User_Id = user_Id;
		Restaurant_Id = restaurant_Id;
		Total_Amount = total_Amount;
		Status = status;
		Date = date;
		Payment_Option = payment_Option;
	}


	public Order(int order_Id) {
		super();
		Order_Id = order_Id;
	}


	public int getOrder_Id() {
		return Order_Id;
	}


	public void setOrder_Id(int order_Id) {
		Order_Id = order_Id;
	}


	public int getUser_Id() {
		return User_Id;
	}


	public void setUser_Id(int user_Id) {
		User_Id = user_Id;
	}


	public int getRestaurant_Id() {
		return Restaurant_Id;
	}


	public void setRestaurant_Id(int restaurant_Id) {
		Restaurant_Id = restaurant_Id;
	}


	public double getTotal_Amount() {
		return Total_Amount;
	}


	public void setTotal_Amount(double total_Amount) {
		Total_Amount = total_Amount;
	}


	public String getStatus() {
		return Status;
	}


	public void setStatus(String status) {
		Status = status;
	}


	public String getDate() {
		return Date;
	}


	public void setDate(String date) {
		Date = date;
	}


	public String getPayment_Option() {
		return Payment_Option;
	}


	public void setPayment_Option(String payment_Option) {
		Payment_Option = payment_Option;
	}
	
	
	


}
