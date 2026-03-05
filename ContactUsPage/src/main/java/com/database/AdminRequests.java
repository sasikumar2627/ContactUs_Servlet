package com.database;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.catalina.connector.Response;

import com.database.DAO.DataDAO;

@WebServlet("/adminRequests")
public class AdminRequests extends HttpServlet{
	
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
		
		HttpSession session = req.getSession();
		if (session.getAttribute("adminName") == null) {
			res.sendRedirect("AdminLogin.jsp");
		}
		
		DataDAO dao = new DataDAO();
		
		try {
			req.setAttribute("activeList", dao.getByStatus("active"));
			req.setAttribute("archivedList", dao.getByStatus("archived"));
			
			RequestDispatcher rd = req.getRequestDispatcher("RequestsData.jsp");
			rd.forward(req, res);
			//req.getRequestDispatcher("requestsData.jsp").forward(req, res);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
