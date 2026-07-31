package com.foodapp.dao;

import java.util.List;

import com.foodapp.model.OrderItem;

public interface OrderItemDAO
{
	int  insertOrderItems(OrderItem orderitems);
	List<OrderItem> fetchOrderItems(int orderid);
	OrderItem fetchAllOrderItems();

}
