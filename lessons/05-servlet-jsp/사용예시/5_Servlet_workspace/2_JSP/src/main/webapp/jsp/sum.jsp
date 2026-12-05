<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.ArrayList, java.util.HashSet" errorPage ="error/error.jsp"%>
<%@ page import = "java.sql.Date" %>
<%@ page import = "java.io.File" %>
<%--
	page 지시어 : 현재의 JSP페이지를 컨테이너에서 처리하는데 필요한 각종 속성을 기술하는 부분
		language 		: 사용할 스크립트 언어 유형 
		constenType 	: 웹 브라우저가 받아볼 페이지 인코딩 방식
		pageEncoding 	: JSP파일에 기록된 소스코드 자체의 인코딩 방식
		import 			: 자바의 import와 같다.
		errorPage 		: 현 JSP페이지에서 오류가 발생했을때 호출할 페이지
		isErrorPage 	: 오류를 처리하려고 할때 isErrorPage는 true로 설정 -> exception객체 사용가능
 --%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<!-- HTML 주석 -->
	<%-- JSP주석 애는 개발자도구에서 안보입니다. --%>
	<% // 스크립트릿 : 자바코드 작성하는 부분
		int total = 0;
		for(int i=0; i<=10; i++){
			total += i;
			%>
				이렇게 쓰면 열 번 반복!<br>
		<%
			}
		
			System.out.println("덧셈 끝");
			
			ArrayList<String> list = new ArrayList<String>();
			HashSet<Integer> set = new HashSet<Integer>();
			Date date = new Date(0);
			File f = new File("");
			
			list.add(null);
			list.get(0).charAt(0);
		%>
	<%= total %>
	<br>
	<%-- 표현식 --%>
	expression 출력 : 1부터 10까지의 합은 <span style="color: red; font-size: 16px;"><%= total%></span>입니다.
	<br>
	scriptlet 출력 : 1부터 10까지의 합은 <span style="color: blue; font-size: 16px;"><% out.println(total); %></span>입니다.
	
	
	
	
	
	
	
	
	
</body>
</html>