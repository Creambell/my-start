<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="person.model.vo.Person, java.util.ArrayList" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
	String str1 = "안녕";
	String str2 = new String("안녕");
	
	int big = 10;
	int small = 3;
	Person p1 = new Person("강건강", '남',20);
	Person p2 = new Person("강건강", '남',20);
	
	ArrayList<String> list1 = new ArrayList<String>();
	list1.add(str1);
	ArrayList<String> list2 = new ArrayList<String>();
	ArrayList<String> list3 = null;
	
	pageContext.setAttribute("str1", str1);
	pageContext.setAttribute("str2", str2);
	pageContext.setAttribute("big", big);
	pageContext.setAttribute("small", small);
	pageContext.setAttribute("p1",p1);
	pageContext.setAttribute("p2",p2);
	pageContext.setAttribute("list1",list1);
	pageContext.setAttribute("list2",list2);
	pageContext.setAttribute("list3",list3);
%>
	<h2>EL연산</h2>
	10 곱하기 3 = ${ 10 * 3 }<br>
	100 나누기 3 = ${ 100/3 } 또는 ${ 100 div 3 }<br>
	15 나머지 4 = ${ 15%4 } 또는 ${ 15 mod 4 }<br>
	
	<br>
	
	<b>str1 == str2</b>
	스크립팅 : <%= str1 == str2 %><br>
	el : ${ str1 == str2 } 또는 ${ str1 eq str2 }
	
	<br>
	
	<b>str1 != str2</b>
	스크립팅 : <%= str1 != str2 %><br>
	el : ${ str1 != str2 } 또는 ${ str1 ne str2 }
	
	<br>
	
	big &gt; small : ${ big > small } 또는 ${ big gt small }<br>
	big &lt; small : ${ big < small } 또는 ${ big lt small }<br>
	big >= small : ${ big >= small } 또는 ${ big ge small }<br>
	big &lt;= small : ${ big <= small } 또는 ${ big le small }<br>
	
	<br>
	
	\${ big + small } : ${ big + small }<br>
	
	<br>
	
	<b>p1 == p2</b>
	<!-- 위와 다르게 스트링이 아니면 ==은 false가 뜬다. -->
	스크립팅 : <%= p1 == p2 %><br>
	el : ${ p1 == p2 } 또는 ${ p1 eq p2 }
	
	<br>
	<!--  empty는 안에 비어있는지 검사해줍니다. -->
	\${ empty list1 } = ${ empty list1 }<br>
	\${ empty list2 } = ${ empty list2 }<br>
	\${ list2 == null} = ${ list2 == null} <br>
	\${ empty list3 } = ${ empty list3 }<br>
	\${ list3 == null } = ${ list3 == null }<br>
	
	<br>
	
	&& : ${ true && true } = ${ true and true }, ${ true && false }<br>
	|| : ${ true || false } = ${ true or false }<br>
	! : ${ !true } = ${ not true }
	
	
	
	
</body>
</html>