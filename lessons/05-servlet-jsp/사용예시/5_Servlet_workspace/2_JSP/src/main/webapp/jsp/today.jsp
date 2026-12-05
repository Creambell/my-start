<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import = "java.util.Date"%>
<%
	Date now = new Date();
	String today= String.format("%ty년 %tm월 %td일 %taA",now,now,now,now); 
%>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%=
	  today	 
		%>


</body>
</html>