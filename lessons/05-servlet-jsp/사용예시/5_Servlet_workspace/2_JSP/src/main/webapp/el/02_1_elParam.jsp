<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>EL param테스트</h2>
	<!-- view에서 view로 보내면 파라미터가 한번 보내주니 request안에 파라미터로 보내짐 -->
	<form action="02_2_elParamEnd.jsp">
		<input type="text" name="pname" placeholder="제품명을 입력하세요"><br>
		<input type="number" name="pcount" placeholder="수량을 입력하세요"><br>
		<input type="text" name="option" placeholder="옵션1"><br>
		<input type="text" name="option" placeholder="옵션2"><br>
		<input type="submit" value="제출">
	</form>
	
</body>
</html>