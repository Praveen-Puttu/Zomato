package com.foodapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import com.foodapp.dbcon.DBConnection;
import com.foodapp.model.Order;

public class OrderDAOImp implements OrderDAO
{
	public OrderDAOImp()
	{
	con=DBConnection.getConnection();
	}
	private int x;
	
	private Connection con;
	private PreparedStatement pstmt;
	private ResultSet resultSet;
	private Statement stmt;

	
	@Override
	public int insertOrder(Order order)
	{
		final String INSERT_QUERY ="INSERT INTO orders(User_Id, Restaurant_Id, Total_Amount, Status, Payment_Option) VALUES(?,?,?,?,?)";
		 try
		 {
			pstmt=con.prepareStatement(INSERT_QUERY);
			pstmt.setInt(1, order.getUser_Id());
			pstmt.setInt(2, order.getRestaurant_Id());
			pstmt.setDouble(3, order.getTotal_Amount());
			pstmt.setString(4, order.getStatus());;
			pstmt.setString(5, order.getPayment_Option());
			
			x = pstmt.executeUpdate();
			System.out.println(x+ " Rows are Inserted");			
		 }
		 catch (SQLException e)
		 {
			e.printStackTrace(); 
		 }
		 
		return 0;
	}

	@Override
	public List<Order> getAllOrders()
	{
		final String FETCHALL_QUERY ="SELECT * FROM orders";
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

	@Override
	public int updateOrderByOrderID(Order order)
	{
		final String UPDATE_QUERY ="UPDATE orders SET User_Id=?, Restaurant_Id=?, Total_Amount=?, Status=?, Payment_Option=? WHERE Order_Id=?";

		    try
		    {
		        pstmt = con.prepareStatement(UPDATE_QUERY);
		        pstmt.setInt(1, order.getUser_Id());
		        pstmt.setInt(2, order.getRestaurant_Id());
		        pstmt.setDouble(3, order.getTotal_Amount());
		        pstmt.setString(4, order.getStatus());
		        pstmt.setString(5, order.getPayment_Option());
		        pstmt.setInt(6, order.getOrder_Id());	      

		        x = pstmt.executeUpdate();

		        System.out.println(x + " Rows Updated");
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
	                    resultSet.getInt("OrderHistoty_Id") + " " +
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
