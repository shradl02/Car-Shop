package com.carshop.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.carshop.model.Car;
import com.carshop.util.DBConnection;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/viewCars")
public class ViewCarServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		 ArrayList<Car> carList = new ArrayList<>();
		 
		 
		try {
			Connection con = DBConnection.getConnection();
			 String sql = "SELECT * FROM car";
			 PreparedStatement ps = con.prepareStatement(sql);;
			 ResultSet rs = ps.executeQuery();
			
			 while (rs.next()) {
	                Car car = new Car();
	                car.setCarName(rs.getString("car_name"));
	                car.setCompany(rs.getString("company"));
	                car.setModelYear(rs.getInt("model_year"));
	                car.setPrice(rs.getDouble("price"));
	                
	                carList.add(car);
	                car.setStatus(rs.getString("status"));
	                car.setCarId(rs.getInt("car_id"));

	                

	            }
			 
			 
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		 req.setAttribute("cars", carList);
	        RequestDispatcher rd = req.getRequestDispatcher("viewCars.jsp");
	        rd.forward(req, resp);
        
	
	}

}
