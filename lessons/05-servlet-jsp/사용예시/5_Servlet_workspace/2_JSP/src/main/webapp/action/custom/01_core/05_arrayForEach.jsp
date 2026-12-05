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
	<%
		String[] nameArr = {"신형만","봉미선","신짱구","신짱아","흰둥이"};
		request.setAttribute("family", nameArr);
	%>
	<h1>우리 가족 - scriptet</h1>	
	<ol>
		<% for(String f : nameArr){ %>
			<li><%= f %></li>
		<% } %>
	</ol>
	
	<h1>우리 가족 - customActionTag</h1>
	<!-- 내가 돌릴 변수는 items 안에다가 넣어주면됩니다. -->
	<ol>
		<c:forEach var="f" items="${ family }" varStatus="vs">
			<li>
				${ f }<br>
				vs.first : ${ vs.first }<br>
				vs.last : ${ vs.last }<br>
				vs.count : ${ vs.count }<br>
				vs.index : ${ vs.index }<br>
				vs.current : ${ vs.current }<br>
			</li>
		</c:forEach>
	</ol>
	
</body>
</html>