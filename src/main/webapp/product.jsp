<%@page import="java.util.List"%>
<%@page import="com.stockforge.entity.Supplier"%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ include file="protected_pages.jsp"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Product Registration</title>
</head>
<body>

<%
	String errorMessage = (String) request.getAttribute("errorMessage");

	if (errorMessage != null) {
%>

<p style="color:red;"><%=errorMessage%></p>

<%
	}
%>

<%
	String successMessage = (String) request.getAttribute("successMessage");

	if (successMessage != null) {
%>

<p style="color:green;"><%=successMessage%></p>

<%
	}
%>

<form action="product" method="post">

	Product Name: <input type="text" name="productName"> &nbsp;&nbsp;&nbsp;&nbsp;

	Product Brand: <input type="text" name="productBrand"> <br><br>

	Supplier:
	<select name="supplierId">

		<option value="">-- Select Supplier --</option>

<%
	List<Supplier> supplierList = (List<Supplier>) request.getAttribute("suppliers");

	if (supplierList != null) {

		for (Supplier supplier : supplierList) {
%>

		<option value="<%=supplier.getSupplierId()%>"><%=supplier.getSupplierName()%></option>

<%
		}
	}
%>

	</select>

	<br><br>

	SKU: <input type="text" name="sku"> <br><br>

	Category: <input type="text" name="categoryName"> &nbsp;&nbsp;&nbsp;&nbsp;

	Units Name: <input type="text" name="unitsName"> <br><br>

	Purchase Price: <input type="text" name="purchasePrice"> &nbsp;&nbsp;&nbsp;&nbsp;

	Description: <input type="text" name="description"> <br><br>

	<input type="submit" value="Save Product">

</form>

</body>
</html>