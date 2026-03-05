package com.database.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.database.Contact;

public class DataDAO {

	String url = "jdbc:postgresql://localhost:5432/JDBC";
	String username = "postgres";
	String password = "S@si";
	
	
	public boolean addData(String name, String email, String message) throws ClassNotFoundException, SQLException {
		
		String query = "insert into contactus(name, email, message, createdAt, updatedAt) values(?, ?, ?, ?, ?)";
		
		Class.forName("org.postgresql.Driver");
		Connection con = DriverManager.getConnection(url, username, password);
		PreparedStatement st = con.prepareStatement(query);
		
		String date =String.valueOf(LocalDate.now());
		
		st.setString(1, name);
		st.setString(2, email);
		st.setString(3, message);
		st.setString(4, date);
		st.setString(5, date);
		int updated = st.executeUpdate();
		if(updated>0) {
			return true;
		}
		return false;
	}
	
	public List<Contact> getByStatus(String status) throws ClassNotFoundException, SQLException{
		
		String query = "select * from contactus where status = ?";
		
		Class.forName("org.postgresql.Driver");
		Connection con = DriverManager.getConnection(url, username, password);
		PreparedStatement st = con.prepareStatement(query);
		
		st.setString(1, status);
		
		ResultSet rs = st.executeQuery();
		
		List<Contact> list = new ArrayList<>();
		
		while(rs.next()) {
			Contact c = new Contact(
					rs.getInt("id"),
					rs.getString("name"),
					rs.getString("email"),
					rs.getString("message"),
					rs.getString("status"),
					rs.getDate("createdAt"),
					rs.getDate("updatedAt")
					);
			list.add(c);
		}
		
		return list;
	}
	
	public void archive(int id) {
		String date = String.valueOf(LocalDate.now());
		
		String query = "UPDATE contactus SET status='archived' WHERE id=?";
		String updating = "Update contactus SET updatedAt=? WHERE id=?";
		
		try {
			Class.forName("org.postgresql.Driver");
			Connection con = DriverManager.getConnection(url, username, password);
			PreparedStatement st = con.prepareStatement(query);
			PreparedStatement updatingStatement = con.prepareStatement(updating);
			
			st.setInt(1, id);
			st.executeUpdate();
			
			updatingStatement.setString(1, date);
			updatingStatement.setInt(2, id);
			updatingStatement.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public void active(int id) {
		String date = String.valueOf(LocalDate.now());

		String query = "UPDATE contactus SET status='active' WHERE id=?";
		
		String updating = "UPDATE contactus SET updatedAt=? WHERE ID=? ";
		try {
			Class.forName("org.postgresql.Driver");
			Connection con = DriverManager.getConnection(url, username, password);
			PreparedStatement st = con.prepareStatement(query);
			PreparedStatement updatingStatement = con.prepareStatement(updating);
			
			st.setInt(1, id);
			st.executeUpdate();
			
			updatingStatement.setString(1, date);
			updatingStatement.setInt(2, id);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
}
