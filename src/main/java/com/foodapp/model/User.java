package com.foodapp.model;

public class User
{
	public int User_Id;
	public String User_Name;
	public String Password;
	public String Email;
	public String Address;
	public String Role;

	public User(int userid, String username, String password, String email, String address, String role)
	{
		super();
		this.User_Id = userid;
		this.User_Name = username;
		this.Password = password;
		this.Email = email;
		this.Address = address;
		this.Role = role;
	}

	public User(String username, String password, String email, String address, String role)
	{
		super();
		this.User_Name = username;
		this.Password = password;
		this.Email = email;
		this.Address = address;
		this.Role = role;
	}
	

	public User(String user_Name, String password, String email, String address) {
		super();
		User_Name = user_Name;
		Password = password;
		Email = email;
		Address = address;
	}

	public User() {
		super();
	}

	public User(int userid) {
		super();
		this.User_Id = userid;
	}

	public int getUser_Id() {
		return User_Id;
	}

	public void setUser_Id(int user_Id) {
		User_Id = user_Id;
	}

	public String getUser_Name() {
		return User_Name;
	}

	public void setUser_Name(String user_Name) {
		User_Name = user_Name;
	}

	public String getPassword() {
		return Password;
	}

	public void setPassword(String password) {
		Password = password;
	}

	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		Email = email;
	}

	public String getAddress() {
		return Address;
	}

	public void setAddress(String address) {
		Address = address;
	}

	public String getRole() {
		return Role;
	}

	public void setRole(String role) {
		Role = role;
	}


}
