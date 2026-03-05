package com.database;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.database.DAO.DataDAO;

@WebServlet("/archiveRequest")
public class Archive extends HttpServlet{

	public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
		
		int id = Integer.parseInt(req.getParameter("id"));
		
		DataDAO dao = new DataDAO();
		dao.archive(id);
		
		res.sendRedirect("adminRequests");
	}
}
