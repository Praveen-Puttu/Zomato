package com.foodapp.servlets;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.foodapp.dao.UserDAO;
import com.foodapp.dao.UserDAOImp;
import com.foodapp.model.User;



@WebServlet("/register")
public class RegisterUser extends HttpServlet {
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String username=req.getParameter("username");
		String password=req.getParameter("password");
		String email=req.getParameter("email");
		String address=req.getParameter("address");
		
		User u=new User(username, password,email,address);
		
		UserDAO ud=new UserDAOImp();
		
		int x=ud.insertUser(u);
		
		if(x==0)
		{
			resp.sendRedirect("failure.html");
			
		}
		else
		{
			resp.sendRedirect("success.html");
		}
		
		
		
		
		
		
		
		
	}
}
