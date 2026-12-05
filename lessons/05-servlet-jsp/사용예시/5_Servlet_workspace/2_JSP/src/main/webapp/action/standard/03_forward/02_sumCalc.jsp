<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
		int first = Integer.parseInt(request.getParameter("firstNum"));
		int second = Integer.parseInt(request.getParameter("secondNum"));
		
		int result = 0;
		for(int i = first; i<=second; i++){
			result +=i;
		}
		
		request.setAttribute("result", result);
	%>
	<!-- 확인해보면 url을 바뀌지않았습니다.
		forward는 req,resp을 전달하는 페이지에
		한번 더 전달하기때문에 03에서도 req,resp을 사용할수있습니다.
		ELServlet에 forward참고 -->
	<jsp:forward page="03_sumView.jsp"/>
	
	
</body>
</html>