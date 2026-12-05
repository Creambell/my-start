<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%

	String name = (String)request.getAttribute("name"); // 다운 캐스팅
	Object age = request.getAttribute("age");
	String gender = (String)request.getAttribute("gender");
	String city = (String)request.getAttribute("city");
	String height = (String)request.getAttribute("height");
	String[] foods = (String[])request.getAttribute("foods");
	int year = (int)request.getAttribute("year"); 
	
%>

<!DOCTYPE html>
<html>
<head>
<title>개인정보 출력화면</title>
<style>
	h2{color: red;}
	span{font-weight: bold;}
	#name{color: orange;}
	#gender{color: yellow; background: black;}
	#age{color: green;}
	#city{color: blue;}
	#height{color : navy;}
	#food{color : purple;}
</style>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>개인취향 테스트 결과(<%= year %>)</h2>
	<span id ='name'> <%= name %> </span>이름 <br>
	<span id ='age'> <%= age %></span> 나이<br>
	<span id ='city'><%= city %> </span>은 사는 도시<br>
	<span id ='height'><%= height %> </span>키고<br>
	<span id ='gender'><%= gender %> </span>성별이예요.<br> 좋아하는 음식은 
	<span id = 'food'>
	<% if(foods != null){ %>
		<% for(int i=0; i< foods.length;i++){ %>
			<% if(i==0){%>
				<%= foods[i] %>
			<% } else {%>
				, <%= foods[i] %>
				<% } %>
			<% } %>
		<%	} else { %>
			 (없음)
		<%	} 	%>
	
	
	</span>입니다.
</body>
</html>