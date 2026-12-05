<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<!--  위부터 != ne param.str1.equals(param.str2) -->
<body>
	<c:if test="${ param.str1 == param.str2  }"> 
		${ param.str1 } 문자열과 ${ param.str2 }두 문자열은 같습니다.
	</c:if>
	
	<br>
	
	<c:if test="${ param.str1 eq param.str2  }">
		${ param.str1 } 문자열과 ${ param.str2 }두 문자열은 같습니다.
	</c:if>
	<%-- 
	<br>
	
	<c:if test="${ param.str1.equlas(param.str2) }">
		${ param.str1 } 문자열과 ${ param.str2 }두 문자열은 같습니다.
	</c:if> --%>
</body>
</html>