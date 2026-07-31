package com.foodapp.model;

public class OrderHistory
{
	private int OrderHistory_Id;
	private int User_Id;
	private int Order_Id;
	private int Total;
	private String Status;
	private String Date;
	
	
	public OrderHistory() {
		super();
	}


	public OrderHistory(int orderHistory_Id, int user_Id, int order_Id, int total, String status, String date) {
		super();
		OrderHistory_Id = orderHistory_Id;
		User_Id = user_Id;
		Order_Id = order_Id;
		Total = total;
		Status = status;
		Date = date;
	}


	public OrderHistory(int user_Id, int order_Id, int total, String status, String date) {
		super();
		User_Id = user_Id;
		Order_Id = order_Id;
		Total = total;
		Status = status;
		Date = date;
	}


	public OrderHistory(int orderHistory_Id) {
		super();
		OrderHistory_Id = orderHistory_Id;
	}


	public int getOrderHistory_Id() {
		return OrderHistory_Id;
	}


	public void setOrderHistory_Id(int orderHistory_Id) {
		OrderHistory_Id = orderHistory_Id;
	}


	public int getUser_Id() {
		return User_Id;
	}


	public void setUser_Id(int user_Id) {
		User_Id = user_Id;
	}


	public int getOrder_Id() {
		return Order_Id;
	}


	public void setOrder_Id(int order_Id) {
		Order_Id = order_Id;
	}


	public int getTotal() {
		return Total;
	}


	public void setTotal(int total) {
		Total = total;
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
	
	
	
	


}
