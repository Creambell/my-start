<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>c:set</h2>
	<c:set var="no1" value="${ param.num1 }"/>
	<c:set var="no2" value="${ param.num2 }"/>
	<%-- 	<c:set var="result" value="${ param.num1 * param.num2 }"/> --%>
	<c:set var="result" value="${ no1*no2 }"/>
	<p> ${ no1 } 곱하기 ${ no2 } = ${ result } 입니다</p>
	
	<h2>c: remove</h2>
	<c:set var="result" value= "9999" scope="request"/>
	삭제 전 \${ result } : ${ result }<br>
	삭제 후 \${ requestScope.result } : ${ requestScope.result }<br>
	
	<br>
	
	<!-- 모든 영역을 제거
		밑은 request의 result만 제거 -->
	<%-- <c:remove var="result"/> --%>
	<c:remove var="result" scope="page"/>
	삭제 후 \${ result } : ${ result }<br>
	삭제 후 \${ requestScope.result } : ${ requestScope.result }<br>
	
	
	
	
	
	
	
</body>
</html>