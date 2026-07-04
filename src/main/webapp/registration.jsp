<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ include file="public_pages.jsp" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Registration</title>
</head>

<body>

<%
	String errorMessage = (String) request.getAttribute("errorMessage");

	if(errorMessage != null){
%>

<p style="color:red;"><%= errorMessage %></p>


<%
	}
%>

User Registration:
<br><br>

<form action="register" method="post">

	Username: <input type="text" name="username"> &nbsp;&nbsp;&nbsp;&nbsp;
	Password: <input type="password" name="password"> <br><br>
	First Name: <input type="text" name="firstname"> &nbsp;&nbsp;&nbsp;&nbsp;
	Last Name: <input type="text" name="lastname"> <br><br>
	Email: <input type="email" name="email"> &nbsp;&nbsp;&nbsp;&nbsp;
	Phone: <input type="tel" name="phone"> <br><br>
	Role:
	<select name="role" required>

		<option value="">-- Select Role --</option>
		<option value="1">Admin</option>
		<option value="2">Store Manager</option>
		<option value="3">Purchase Manager</option>
		<option value="4">Customer Care</option>
		<option value="5">Warehouse Staff</option>

	</select> &nbsp;&nbsp;&nbsp;&nbsp;
	<input type="checkbox" name="active"> Active
	<br><br><br>

	<input type="submit" value="Register">

</form>

</body>
</html>