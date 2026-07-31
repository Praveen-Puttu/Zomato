package com.foodapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import com.foodapp.dbcon.DBConnection;
import com.foodapp.model.Restaurant;

public class RestaurantDAOImp implements RestaurantDAO
{
	private PreparedStatement pstmt;
	private Connection con;
	private int x;
	private ResultSet resultSet;
	private Statement stmt;
	public RestaurantDAOImp() {
		con = DBConnection.getConnection();
	}

	@Override
	public int insertRestaurant(Restaurant res) {
		final String INSERT_QUERY ="INSERT INTO restaurant(Restaurant_Name,Cuisine_Type,Delivery_Time,Is_Active,Ratings,ImgPath) VALUES(?,?,?,?,?,?)";

		try {

			pstmt = con.prepareStatement(INSERT_QUERY);

			pstmt.setString(1, res.getRestaurant_Name());
			pstmt.setString(2, res.getCuisine_Type());
			pstmt.setInt(3, res.getDelivery_Time());
			pstmt.setBoolean(4, res.isIs_Active());
			pstmt.setDouble(5, res.getRatings());
			pstmt.setString(6, res.getImgPath());

			x = pstmt.executeUpdate();
			System.out.println(x+" Rows Inserted");


		} catch (SQLException e) {
			e.printStackTrace();
		}

		return x;
	}

	@Override
	public List<Restaurant> getAllRestaurants() {
		final String FEATCHALL_QUERY="select * from restaurant";		
		try
		{
			stmt=con.createStatement();
			resultSet=stmt.executeQuery(FEATCHALL_QUERY);			
			disp();
		}
		catch (SQLException e)
		{			
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public Restaurant getRestaurantByID(int Restaurant_Id) {
		final String FEATCHSPECIFIC_QUERY="select * from restaurant Where Restaurant_Id=?";

		try
		{
			pstmt=con.prepareStatement(FEATCHSPECIFIC_QUERY);
			pstmt.setInt(1, Restaurant_Id);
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
	public int deleteRestaurantByID(int Restaurant_Id) {
		final String DELETE_QUERY="DELETE from restaurant where Restaurant_Id=?";
		try
		{
			pstmt=con.prepareStatement(DELETE_QUERY);
			pstmt.setInt(1, Restaurant_Id );		
			int x = pstmt.executeUpdate();	
			System.out.println(x + " Rows Are Deleted");
		}
		catch (SQLException e)
		{			
			e.printStackTrace();
		}		
		return x;
	}

	@Override
	public int updateRestaurantByID(Restaurant res) {
		final String UPDATE_QUERY =
				"UPDATE restaurant SET Restaurant_Name=?, Cuisine_Type=?, Delivery_Time=?, Is_Active=?, Ratings=?, ImgPath=? WHERE Restaurant_Id=?";

		try {

			pstmt = con.prepareStatement(UPDATE_QUERY);

			pstmt.setString(1, res.getRestaurant_Name());
			pstmt.setString(2, res.getCuisine_Type());
			pstmt.setInt(3, res.getDelivery_Time());
			pstmt.setBoolean(4, res.isIs_Active());
			pstmt.setDouble(5, res.getRatings());
			pstmt.setString(6, res.getImgPath());
			pstmt.setInt(7, res.getRestaurant_Id());

			x = pstmt.executeUpdate();
			System.out.println(x+"Rows are Updated");

		} 		catch (SQLException e)
		{
			e.printStackTrace();
		}

		return x;

	}




	public void disp() {
		try {
			while (resultSet.next()) {
				System.out.println(
						resultSet.getInt("Restaurant_Id") + " " +
								resultSet.getString("Restaurant_Name") + " " +
								resultSet.getString("Cuisine_Type") + " " +
								resultSet.getInt("Delivery_Time") + " " +
								resultSet.getBoolean("Is_Active") + " " +
								resultSet.getDouble("Ratings") + " " +
								resultSet.getString("ImgPath")
						);		
			}
		} catch (SQLException e) {

			e.printStackTrace();
		}

	}

}
