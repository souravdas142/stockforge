<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file="protected_pages.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Supplier Registration</title>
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

<h3>Supplier Registration</h3>

<form action="supplier" method="post">

	Supplier Code: <input type="text" name="supplierCode"> &nbsp; &nbsp; &nbsp; &nbsp;
	Supplier Name: <input type="text" name="supplierName"> <br><br>
	Contact Person: <input type="text" name="contactPerson"> &nbsp; &nbsp; &nbsp; &nbsp;
	Email: <input type="email" name="email"> <br><br>
	Phone: <input type="tel" name="phone"> &nbsp; &nbsp; &nbsp; &nbsp;
	Address: <br>
	<textarea rows="4" cols="40" name="address"></textarea> <br><br>
	<input type="checkbox" name="active" checked> Active
	<br><br>
	<input type="submit" value="Save Supplier">

</form>


</body>
</html>