package com.foodapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.foodapp.dbcon.DBConnection;
import com.foodapp.model.OrderHistory;

public class OrderHistoryDAOImp implements OrderHistoryDAO
{
	private Connection con;
	private PreparedStatement pstmt;
	private ResultSet resultSet;
	private int x;

	public OrderHistoryDAOImp() {
		con=DBConnection.getConnection();
	}

	@Override
	public OrderHistory fetchOrderHistoryByUserId(int User_Id)
	{
		final String FETCH_QUERY ="SELECT * FROM OrderHistory WHERE User_Id = ?";
		
		try
		{
			pstmt=con.prepareStatement(FETCH_QUERY);
			pstmt.setInt(1, User_Id);
			resultSet=pstmt.executeQuery();
			disp();
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public int insertOrderHistory(OrderHistory orderhistory)
	{
		final String INSERT_QUERY =
				"INSERT INTO OrderHistory (User_Id, Order_Id, Total, Status) " +
				"SELECT User_Id, Order_Id, Total_Amount, Status " +
				"FROM Orders " +
				"WHERE Order_Id = ? ";
		try
		{
			pstmt=con.prepareStatement(INSERT_QUERY);			
			pstmt.setInt(1, orderhistory.getOrder_Id());
			x=pstmt.executeUpdate();
			System.out.println(x+" Rows are inserted");
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}
		return x;
	}

	@Override
	public int updateOrderHistory(int orderHistory_Id, String status)
	{
	    final String UPDATE_QUERY =
	            "UPDATE OrderHistory SET Status = ? WHERE OrderHistory_Id = ?";

	    try
	    {
	        pstmt = con.prepareStatement(UPDATE_QUERY);

	        pstmt.setString(1, status);
	        pstmt.setInt(2, orderHistory_Id);

	        x = pstmt.executeUpdate();

	        System.out.println(x + " Rows are updated");
	    }
	    catch (SQLException e)
	    {
	        e.printStackTrace();
	    }

	    return x;
	}
	
	
	public void disp()
	{
	    try
	    {
	        while (resultSet.next())
	        {
	            System.out.println(
	                    resultSet.getInt("OrderHistory_Id") + " " +
	                    resultSet.getInt("User_Id") + " " +
	                    resultSet.getInt("Order_Id") + " " +
	                    resultSet.getDouble("Total") + " " +
	                    resultSet.getString("Status") + " " +
	                    resultSet.getTimestamp("Date"));
	        }
	    }
	    catch (SQLException e)
	    {
	        e.printStackTrace();
	    }
	}

}
