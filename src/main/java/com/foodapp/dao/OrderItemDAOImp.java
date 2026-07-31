package com.foodapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import com.foodapp.dbcon.DBConnection;
import com.foodapp.model.OrderItem;

public class OrderItemDAOImp implements OrderItemDAO
{
	private Connection con;
	private PreparedStatement pstmt;
	private int x;
	private ResultSet resultSet;
	private Statement stmt;

	public OrderItemDAOImp()
	{
		con=DBConnection.getConnection();
	}
	

	@Override
	public int insertOrderItems(OrderItem orderitems)
	{
		 final String INSERT_QUERY =
		            "INSERT INTO orderitem (Order_Id, Menu_Id, Quantity, Subtotal) " +
		            "SELECT ?, ?, ?, Price * ? " +
		            "FROM menu " +
		            "WHERE Menu_Id = ?";	 
		 try
		 {
			pstmt=con.prepareStatement(INSERT_QUERY);
			pstmt.setInt(1, orderitems.getOrder_Id());
			pstmt.setInt(2, orderitems.getMenu_Id());
			pstmt.setInt(3, orderitems.getQuantity());
			pstmt.setInt(4, orderitems.getQuantity());
			pstmt.setInt(5, orderitems.getMenu_Id());
			
			x=pstmt.executeUpdate();
			System.out.println(x +" Rows are Inserted");	
			
		 }
		 catch (SQLException e)
		 {
			 e.printStackTrace();
		 }
		 
		return x;
	}

	@Override
	public List<OrderItem> fetchOrderItems(int orderid)
	{
		 final String FETCHSPECIFIC_QUERY = "SELECT * FROM orderitem WHERE Order_Id = ?";
		 
		 try
		 {
			pstmt=con.prepareStatement(FETCHSPECIFIC_QUERY);
			pstmt.setInt(1, orderid);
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
	public OrderItem fetchAllOrderItems()
	{
		final String FETCHALL_QUERY="SELECT * FROM orderitem";
		
		try
		{
			stmt=con.createStatement();
			resultSet=stmt.executeQuery(FETCHALL_QUERY);
			disp();
			
			
			
			
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}
		

		return null;
	}
	
	public void disp()
	{
	    try
	    {
	        while (resultSet.next())
	        {
	            System.out.println(
	                    resultSet.getInt("OrderItem_Id") + " " +
	                    resultSet.getInt("Order_Id") + " " +
	                    resultSet.getInt("Menu_Id") + " " +
	                    resultSet.getInt("Quantity") + " " +
	                    resultSet.getDouble("Subtotal"));
	        }
	    }
	    catch (SQLException e)
	    {
	        e.printStackTrace();
	    }
	}

}
