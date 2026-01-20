package com.carshop.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.carshop.util.DBConnection;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		

        int total = 0, available = 0, sold = 0;
        
       
        
        try {
        	 Connection con = DBConnection.getConnection();
			PreparedStatement ps1 = con.prepareStatement(
			        "SELECT COUNT(*) FROM car");
			
			 ResultSet rs1 = ps1.executeQuery();
	            if (rs1.next()) total = rs1.getInt(1);

	         // Available cars
	            PreparedStatement ps2 = con.prepareStatement(
	                    "SELECT COUNT(*) FROM car WHERE status='AVAILABLE'");
	            ResultSet rs2 = ps2.executeQuery();
	            if (rs2.next()) available = rs2.getInt(1);
	            
	            // Sold cars
	            PreparedStatement ps3 = con.prepareStatement(
	                    "SELECT COUNT(*) FROM car WHERE status='SOLD'");
	            ResultSet rs3 = ps3.executeQuery();
	            if (rs3.next()) sold = rs3.getInt(1);
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
        req.setAttribute("total", total);
        req.setAttribute("available", available);
        req.setAttribute("sold", sold);

        RequestDispatcher rd = req.getRequestDispatcher("dashboard.jsp");
        rd.forward(req, resp);
	}

	
}
