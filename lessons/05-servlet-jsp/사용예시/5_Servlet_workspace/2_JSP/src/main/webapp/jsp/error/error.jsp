<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isErrorPage="true"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Error!!!</h1>
	<%= exception %><br>
	<%= exception.getClass().getName() %><br>
	<%= exception.getMessage()%><br>`
	
	<hr>
	
	<h2>
		에러가 발생한 날짜는
		<span style="Color: yellowgreen;">
			<%@ include file ="../today.jsp" %>
		</span>
		
		<%-- <% String today = " 맑음";%> --%>
		
	</h2>
	
	
	
	
</body>
</html>