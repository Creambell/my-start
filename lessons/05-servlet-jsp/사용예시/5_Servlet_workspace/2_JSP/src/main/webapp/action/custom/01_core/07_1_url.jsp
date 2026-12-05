<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<a href="07_2_urlEnd.jsp?pname=햄버거&pcount=25&option=세트&option=콜라">쿼리스트링</a>
	
	<hr>
	
	<c:url value = "07_2_urlEnd.jsp" var = "here">
		<c:param name ="pname" value="치킨"/>
		<c:param name ="pcount" value="25"/>
		<c:param name ="option" value="세트"/>
		<c:param name ="option" value="사이다"/>
	</c:url>
	<a href="${ here }">c:url</a>
	
	
	
</body>
</html>