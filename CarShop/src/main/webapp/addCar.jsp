<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ include file="navbar.jsp" %>
 
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Car</title>
 <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="container mt-5">

<h3>Add New Car</h3>

<form action="addCar" method="post">

    <div class="mb-3">
        <label>Car Name</label>
        <input type="text" name="carName" class="form-control" required>
    </div>

    <div class="mb-3">
        <label>Company</label>
        <input type="text" name="company" class="form-control" required>
    </div>

    <div class="mb-3">
        <label>Model Year</label>
        <input type="number" name="modelYear" class="form-control" required>
    </div>

    <div class="mb-3">
        <label>Price</label>
        <input type="number" name="price" class="form-control" required>
    </div>

    <button type="submit" class="btn btn-primary">Add Car</button>

</form>

</body>
</html>