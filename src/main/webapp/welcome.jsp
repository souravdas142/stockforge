<%@page import="org.apache.logging.log4j.LogManager"%>
<%@page import="org.apache.logging.log4j.Logger"%>
<%@page import="com.stockforge.entity.AppUser"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file="protected_pages.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Wellcome</title>
</head>
<body>

	<%!private static final Logger logger = LogManager.getLogger("sourav.das"); %>

	<%
		
		
		AppUser user = (AppUser)session.getAttribute("loggedInUser");
		
		//logger.debug("user information wellcome: ");
		//logger.debug(user);
		
		String username = user.getUsername();
	
		logger.debug("wellcome {}",username);
		
		String appName = (String)application.getAttribute("appName");
		
	
	
	%>
	
	Wellcome <%=username %> to <%=appName %>

</body>
</html>