<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>fmt : 날짜, 시간, 숫자 데이터의 출력 형식을 지정할 때</h2>
	
	<h3>숫자 데이터 포맷 지정 : formatNumber</h3>
	천단위 구분 기호 : <fmt:formatNumber value="123456789"/><br>
	숫자 그대로 출력 : <fmt:formatNumber value="123456789" groupingUsed="false"/><br>
	
	<h3>실수값 소숫점 아래 자리수 지정 : pattern</h3>
	<!-- 소숫점 3째자리까지는 알려주고 이후는 반올림 -->
	<fmt:formatNumber value="1.234567"/><br>
	#을 사용한 경우 : <fmt:formatNumber value="1.239567" pattern="#.##"/><br>
	#을 사용한 경우 : <fmt:formatNumber value="1.2" pattern="#.##"/><br>
	0을 사용한 경우 : <fmt:formatNumber value="1.2" pattern="#.00"/><br>
	
	<h3>type속성으로 백분율, 통화기호 표시</h3>
	<fmt:formatNumber value="0.12" type="percent"/><br>
	<fmt:formatNumber value="123456789" type="currency"/><br>
	<fmt:formatNumber value="123456789" type="currency" currencySymbol="$"/><br>
	
	¤문제가 생길 경우
	<fmt:setLocale value="ko_kr"/>
	<fmt:formatNumber value="123456789" type="currency"/><br>
	
	
</body>
</html>