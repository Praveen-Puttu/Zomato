package com.foodapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.List;

import com.foodapp.dbcon.DBConnection;
import com.foodapp.model.User;

public class UserDAOImp implements UserDAO
{

	private Connection con;
	private PreparedStatement pstmt;
	private int x;
	public ResultSet resultSet;
	private Statement stmt;

	public UserDAOImp() {
		con = DBConnection.getConnection();
	}
	@Override
	public int insertUser(User user) {
		final String INSERT_QUERRY="INSERT INTO user(User_Name,Password,Email,Address,Role) VALUES(?,?,?,?,?)";
		try
		{
			pstmt=con.prepareStatement(INSERT_QUERRY);
			pstmt.setString(1, user.getUser_Name());
			pstmt.setString(2, user.getPassword());
			pstmt.setString(3, user.getEmail());
			pstmt.setString(4, user.getAddress());
			pstmt.setString(5, user.getRole());

			x=pstmt.executeUpdate();
			System.out.println(x+" Row Inserted");			
		}
		catch (SQLIntegrityConstraintViolationException e1) {
			System.out.println("The value Entered Is already Taken Please enter a New Value");			
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}
		return x;
	}


	@Override
	public int updateUserByID(User user) {	


		final String UPDATE_QUERY="UPDATE user set username=?,password=?,email=?,address=?,role=? where user_id=?";

		try
		{
			pstmt=con.prepareStatement(UPDATE_QUERY);
			pstmt.setString(1, user.getUser_Name());
			pstmt.setString(2, user.getPassword());
			pstmt.setString(3, user.getEmail());
			pstmt.setString(4, user.getAddress());
			pstmt.setString(5, user.getRole());
			pstmt.setInt(6, user.getUser_Id());

			int x=pstmt.executeUpdate();	
			System.out.println(x + " Rows Updated");


		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}

		return x;
	}

	@Override
	public int deleteUserByID(int userid) {

		final String DELETE_QUERY="DELETE from user where user_id=?";
		try
		{
			pstmt=con.prepareStatement(DELETE_QUERY);
			pstmt.setInt(1, userid );		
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
	public User getUserByID(int userid) {

		final String FEATCHSPECIFIC_QUERY="select * from user Where user_id=?";

		try
		{
			pstmt=con.prepareStatement(FEATCHSPECIFIC_QUERY);
			pstmt.setInt(1, userid);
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
	public List<User> getAllUser() {

		final String FEATCHALL_QUERY="select * from user";		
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


	public void disp() {
		try {
			while (resultSet.next()) {
				System.out.println(resultSet.getInt("User_Id")+" "+
						resultSet.getString("User_Name")+" "+
						resultSet.getString("Password")+" "+
						resultSet.getString("Email")+" "+
						resultSet.getString("Address")+" "+
						resultSet.getString("Role")	);		
			}
		} catch (SQLException e) {

			e.printStackTrace();
		}

	}

}
