package com.database;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/validateAdmin")
public class ValidateAdmin extends HttpServlet{

	public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
		
		String name = (String) req.getParameter("adminName");
		String password = (String) req.getParameter("adminPassword");
		
		if(name.equals("sasi") && password.equals("sasi")){
			HttpSession session = req.getSession();
			session.setAttribute("adminName", name);
			
			res.sendRedirect("adminRequests");
		}else {
			res.sendRedirect("AdminLogin.jsp");
		}
		
	}
}
