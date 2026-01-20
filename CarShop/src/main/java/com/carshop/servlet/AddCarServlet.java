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

@WebServlet("/addCar")
public class AddCarServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String carName = req.getParameter("carName");
        String company = req.getParameter("company");
        int modelYear = Integer.parseInt(req.getParameter("modelYear"));
        double price = Double.parseDouble(req.getParameter("price"));
        
        
        
       
        try {
        	Connection con = DBConnection.getConnection();
        	 String sql = "INSERT INTO car (car_name, company, model_year, price) VALUES (?, ?, ?, ?)";
			PreparedStatement ps = con.prepareStatement(sql);
			
			 ps.setString(1, carName);
	            ps.setString(2, company);
	            ps.setInt(3, modelYear);
	            ps.setDouble(4, price);

	            ps.executeUpdate();

	            resp.sendRedirect("addCar.jsp");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	
}
