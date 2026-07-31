package com.foodapp.model;

public class OrderItem
{
	private int OrderItem_Id;
	private int Order_Id;
	private int Menu_Id;
	private int Quantity;
	private int Subtotal;
	
	public OrderItem() {
		super();
	}

	public OrderItem(int orderItem_Id, int order_Id, int menu_Id, int quantity, int subtotal) {
		super();
		OrderItem_Id = orderItem_Id;
		Order_Id = order_Id;
		Menu_Id = menu_Id;
		Quantity = quantity;
		Subtotal = subtotal;	
	}

	public OrderItem(int order_Id, int menu_Id, int quantity, int subtotal) {
		super();
		Order_Id = order_Id;
		Menu_Id = menu_Id;
		Quantity = quantity;
		Subtotal = subtotal;
	}

	public OrderItem(int orderItem_Id) {
		super();
		OrderItem_Id = orderItem_Id;
	}

	public int getOrderItem_Id() {
		return OrderItem_Id;
	}

	public void setOrderItem_Id(int orderItem_Id) {
		OrderItem_Id = orderItem_Id;
	}

	public int getOrder_Id() {
		return Order_Id;
	}

	public void setOrder_Id(int order_Id) {
		Order_Id = order_Id;
	}

	public int getMenu_Id() {
		return Menu_Id;
	}

	public void setMenu_Id(int menu_Id) {
		Menu_Id = menu_Id;
	}

	public int getQuantity() {
		return Quantity;
	}

	public void setQuantity(int quantity) {
		Quantity = quantity;
	}

	public int getSubtotal() {
		return Subtotal;
	}

	public void setSubtotal(int subtotal) {
		Subtotal = subtotal;
	}
	

}
