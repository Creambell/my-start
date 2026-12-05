<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="person.model.vo.Person"%>
    
   <%-- <%
    	Person person = (Person)request.getAttribute("p");
    	String beverage = (String)request.getAttribute("beverage");
    	int year=(int)request.getAttribute("year");
    	String[] products = (String[])request.getAttribute("products");
    	String book = (String)session.getAttribute("book");
    	String movie = (String)application.getAttribute("movie");
    %> --%>

    
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
	
</style>
</head>
<body>
	<h2>scriptlet을 통해 scope에 저장된 데이터 출력하기</h2>
	<%-- 	<h4>개인 정보(<%= year %>)</h4>
		이름 :	<%= person.getName() %>
		성별 :	<%= person.getGender() %>
		나이 :	<%= person.getAge() %>
		<h4>취향 정보</h4>
		<%= person.getName() %>님이 가장 좋아하는 음료 : <%= beverage %><br>
		<%= person.getName() %>님이 가장 좋아하는 물건 : <%= products[0] %>,<%= products[1] %>,<%= products[2] %>
		<%= person.getName() %>님이 가장 좋아하는 도서 : <%= book %>
		<%= person.getName() %>님이 가장 좋아하는 영화 : <%= movie %>
 --%>
	<hr>
	
	<h2>el의 내장객체 xxxScorpe를 통해 저장된 데이터 출력하기</h2>
	<h4>개인 정보(${ requestScope.year })</h4>
		이름 :	${ requestScope.p.name }<br><!-- el 방식 -->
		성별 :	${ requestScope.p.gender }<br>
		나이 :	${ requestScope.p.age }<br>
		<h4>취향 정보</h4>
		${ requestScope.p.name }님이 가장 좋아하는 음료 : ${ requestScope.beverage }<br>
		${ requestScope.p.name }님이 가장 좋아하는 물건 : ${ requsetScope.products[0] } ,
		${ requsetScope.products[1] }  ,${ requsetScope.products[2] }  <br>
		${ requestScope.p.name }님이 가장 좋아하는 도서 : ${ sessionScope.book }<br> <!-- el은 아무것도 표시하지 않아요. 세션과 어플리케이션을 확인할것 -->
		${ requestScope.p.name }님이 가장 좋아하는 영화 : ${ applicationScope.movie }<br>
	
	<hr>
	
	<h2>scope를 생략하여 저장된 데이터 출력하기</h2>
	<p>
		el내장객체 pageScope, requestScope, sessionScope, applicationScope는 생략이 가능함<br>
		여러 scope에 동일한 속성을 기록하고 이름 충돌(name conflict)이 의심되면 명시적으로 scope를 지정해야 함<br>
		el은 pageScope -> requestScope->sessionScope->applicationScope 순으로 찾음
	</p>
	<h4>개인 정보(${ year })</h4>
		이름 :	${ p.name }<br><!-- el 방식 -->
		성별 :	${ p.gender }<br>
		나이 :	${ p.age }<br>
		<h4>취향 정보</h4>
		${ p.name }님이 가장 좋아하는 음료 : ${ beverage }<br>
		${ p.name }님이 가장 좋아하는 물건 : ${ products[0] } ,
		${ products[1] }  ,${ products[2] }  <br>
		${ p.name }님이 가장 좋아하는 도서 : ${ book }<br> <!-- el은 아무것도 표시하지 않아요. 세션과 어플리케이션을 확인할것 -->
		${ p.name }님이 가장 좋아하는 영화 : ${ movie }<br>
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
</body>
</html>