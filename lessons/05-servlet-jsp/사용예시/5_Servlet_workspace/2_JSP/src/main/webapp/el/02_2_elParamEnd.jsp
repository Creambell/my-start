<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>주문 내역</h2>
	상품 명 : <%= request.getParameter("pname") %><br> 
	수량 : <%= request.getParameter("pcount") %><br>
	옵션1 : <%= request.getParameterValues("option")[0] %><br>
	옵션2 : <%= request.getParameterValues("option")[1] %><br>

	<hr>
	
	<h2>주문 내역</h2>
	<!-- el방식이지만 el은 단순히 파라미터에 담아온 값을 찾을수없다 
		param.을 붙여주면 파라미터값을 찾아올수있다.
		배열은 항상 Values을 붙여줄것+-->
	상품 명 : ${ param.pname }<br> 
	수량 :  ${ param.pcount }<br>
	옵션1 : ${ paramValues.option[0] }<br>
	옵션2 : ${ paramValues.option[1] }<br>
	

</body>
</html>