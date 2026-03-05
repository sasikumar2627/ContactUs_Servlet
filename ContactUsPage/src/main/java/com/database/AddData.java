package com.database;


import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.database.DAO.DataDAO;


@WebServlet("/addData")
public class AddData extends HttpServlet{
	
	public void doGet(HttpServletRequest req, HttpServletResponse res) {
		
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String message = req.getParameter("message");
		
		DataDAO dao = new DataDAO();
		try {
			if(dao.addData(name, email, message)) {
				HttpSession session = req.getSession();
				session.setAttribute("name", name);
				
				res.sendRedirect("Success.jsp");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
