<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file="public_pages.jsp" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
</head>

<body>

<%
    String appName = (String) application.getAttribute("appName");
%>

<%
	String errorMessage = (String) request.getAttribute("errorMessage");

	if(errorMessage != null){
%>

<p style="color:red;"><%= errorMessage %></p>

<%
	}
%>

Welcome to <%= appName %>. Please login.

<br><br>

<form action="login" method="post">

    Username: <input type="text" name="username">
    <br><br>

    Password: <input type="password" name="password">
    <br><br>

    <input type="checkbox" name="rememberMe"> Remember Me

    <br><br>

    <input type="submit" value="Login">

</form>

</body>
</html>