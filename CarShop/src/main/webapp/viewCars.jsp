<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.*, com.carshop.model.Car" %>
    <%@ include file="navbar.jsp" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Cars</title>
 <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="container mt-5">

<h3>Car Inventory</h3>

<table class="table table-bordered table-striped">
    <thead>
        <tr>
            <th>Car Name</th>
            <th>Company</th>
            <th>Year</th>
            <th>Price</th>
            <th>Status</th>
            <th>Action</th>
            
        </tr>
    </thead>
    <tbody>

<%
    List<Car> cars = (List<Car>) request.getAttribute("cars");
    for (Car car : cars) {
%>
        <tr>
            <td><%= car.getCarName() %></td>
            <td><%= car.getCompany() %></td>
            <td><%= car.getModelYear() %></td>
            <td><%= car.getPrice() %></td>
            <td>
                <span class="<%= car.getStatus().equals("AVAILABLE") ? "text-success" : "text-danger" %>">
                    <%= car.getStatus() %>
                </span>
            </td>
            <td>
              <% if(car.getStatus().equals("AVAILABLE")) { %>
                 <a href="sellCar?id=<%= car.getCarId() %>" class="btn btn-danger btn-sm">
                    Sell
                 </a>
                 <% } else { %>
                      Sold
                     <% } %>
                 </td>
            
              </tr>
<%
    }
%>

    </tbody>
</table>

</body>
</html>