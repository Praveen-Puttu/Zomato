package com.foodapp.dao;

import com.foodapp.model.OrderHistory;

public interface OrderHistoryDAO
{
	OrderHistory fetchOrderHistoryByUserId(int User_Id);
	int insertOrderHistory(OrderHistory orderhistory);
	int updateOrderHistory(int OrderHistory_Id,String Status);

}
