package com.carshop.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.carshop.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/sellCar")
public class SellCarServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		int carId = Integer.parseInt(req.getParameter("id"));
		
		
        try {
        	Connection con = DBConnection.getConnection();
            String sql = "UPDATE car SET status='SOLD' WHERE car_id=?";
			PreparedStatement ps = con.prepareStatement(sql);
			  ps.setInt(1, carId);
	            ps.executeUpdate();

	            resp.sendRedirect("viewCars");
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	  
       
}
