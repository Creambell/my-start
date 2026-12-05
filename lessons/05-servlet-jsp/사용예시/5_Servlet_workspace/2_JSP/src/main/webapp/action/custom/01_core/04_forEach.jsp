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
	<!-- for(int i=1;i<=6;i++ -->
	<c:forEach var="i" begin="1" end="6">
		<h${ i }> 반복문 ${ i }</h${ i }>
	</c:forEach>
	
	<hr>
	
	<!-- for(int i=1;i<=6;i+=2 -->
	<c:forEach var="i" begin="1" end="6" step="2">
		<h${ i }> 반복문 ${ i }</h${ i }>
	</c:forEach>
	
	<hr>
	
	<!-- for(int i=6;i<=1;i-- -->
	<c:forEach var="i" begin="1" end="6" >
		<h${ 7 - i }> 반복문 ${ 7 - i }</h${ 7 - i }>
	</c:forEach>
	
	<c:forEach var="i" begin="1" end = "6" varStatus="vs" >
		vs.first : ${ vs.first }<br>
		vs.last : ${ vs.last }<br>
		vs.count : ${ vs.count }<br>
		vs.index : ${ vs.index }<br>
		vs.current : ${ vs.current }<br>
		<h${ i }> 반복문 ${ i }</h${ i }>
	</c:forEach>
	
	
	
	
	
</body>
</html>