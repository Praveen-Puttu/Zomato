package com.foodapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import com.foodapp.dbcon.DBConnection;
import com.foodapp.model.Menu;

public class MenuDAOImp implements MenuDAO
{
	private int x;
	private Connection con;
	private PreparedStatement pstmt;	
	private Statement stmt;
	private ResultSet resultSet;

	public MenuDAOImp()
	{
		con=DBConnection.getConnection();
	}

	@Override
	public int insertMenu(Menu menu)
	{
		final String INSERT_QUERY ="INSERT INTO menu(Restaurant_Id, Item_Name, Description, Price, Is_Available, ImgPath) VALUES(?,?,?,?,?,?)";

		try
		{
			pstmt=con.prepareStatement(INSERT_QUERY);
			pstmt.setInt(1,menu.getRestaurant_Id());
			pstmt.setString(2, menu.getItem_Name());
			pstmt.setString(3, menu.getDescription());
			pstmt.setDouble(4, menu.getPrice());
			pstmt.setBoolean(5, menu.isIs_Available());
			pstmt.setString(6, menu.getImgPath());

			x = pstmt.executeUpdate();
			System.out.println(x + " Rows Are Updated");
		}
		catch (SQLException e)
		{			
			e.printStackTrace();
		}



		return 0;
	}

	@Override
	public List<Menu> getAllMenu()
	{

		final String SELECTALL_QUERY = "SELECT * FROM menu";

		try
		{
			stmt=con.createStatement();
			resultSet=stmt.executeQuery(SELECTALL_QUERY);
			disp();				
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public Menu getMenuByMenuID(int Menu_Id)
	{
		final String SELECTBYMENUID_QUERY = "SELECT * FROM menu WHERE Menu_Id = ?";
		try
		{
			pstmt=con.prepareStatement(SELECTBYMENUID_QUERY);
			pstmt.setInt(1, Menu_Id);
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
	public Menu getMenuByRestaurantID(int Restaurant_Id)
	{
		final String SELECTBYRESTAURANTID_QUERY = "SELECT * FROM menu WHERE Restaurant_Id = ?";
		try
		{
			pstmt=con.prepareStatement(SELECTBYRESTAURANTID_QUERY);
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
	public int deleteMenuByID(int Menu_Id)
	{
		final String DELETE_QUERRY="DELETE FROM menu WHERE Menu_Id = ?";		
		try
		{
			pstmt=con.prepareStatement(DELETE_QUERRY);
			pstmt.setInt(1, Menu_Id);
			x=pstmt.executeUpdate();
			System.out.println(x+" Rows Deleted");
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}
		return x;
	}

	@Override
	public int updateMenuByID(Menu menu)
	{
		final String UPDATE_QUERY ="UPDATE menu SET Restaurant_Id=?, Item_Name=?, Description=?, Price=?, Is_Available=?, ImgPath=? WHERE Menu_Id=?";
		try
		{
			pstmt=con.prepareStatement(UPDATE_QUERY);
			pstmt.setInt(1, menu.getRestaurant_Id());
			pstmt.setString(2, menu.getItem_Name());
			pstmt.setString(3, menu.getDescription());
			pstmt.setDouble(4, menu.getPrice());
			pstmt.setBoolean(5, true);
			pstmt.setString(6, menu.getImgPath());
			pstmt.setInt(7, menu.getMenu_Id());			

			x=pstmt.executeUpdate();
			System.out.println(x+" Rows Deleted");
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
						resultSet.getInt("Menu_Id") + " " +
								resultSet.getInt("Restaurant_Id") + " " +
								resultSet.getString("Item_Name") + " " +
								resultSet.getString("Description") + " " +
								resultSet.getDouble("Price") + " " +
								resultSet.getBoolean("Is_Available") + " " +
								resultSet.getString("ImgPath"));		
			}
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}

	}

}
