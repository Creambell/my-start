<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>JSP표준 액션태그 중 useBean을 사용하여 VO클래스의 객체 정보 불러오기</h2>
	<%-- <% Person person1 = new Person(); %>
	<%= person1 수업은  import="person.model.vo.Person" 떼와서 만듬 %>
	 --%>
	
	 <jsp:useBean id="person1" class="person.model.vo.Person" scope="request"/>
	 
	 <%= person1 %>
	 
	 <br>
	 <!--  getter와 같은역할의 jsp는 getproperty 뭐 가져올지 / 어디서 가져올지 
	 		property=는 person1안에서 setname이 있는지 확인
	 		필드가 아닌 메소드명을 받아옵니다.-->
	 이름 : <%= person1.getName() %>,
	  	<jsp:getProperty property="name" name="person1"/> <br>
	 성별 : <%= person1.getGender() %>,
	 	<jsp:getProperty property="gender" name="person1"/><br>
	 나이 : <%= person1.getAge() %>,
		<jsp:getProperty property="age" name="person1"/><br>
	 
	 <br>
	 
	 <jsp:setProperty property="name" name="person1" value= "강건강"/>
	 <jsp:setProperty property="gender" name="person1" value= "남"/>
	 <jsp:setProperty property="age" name="person1" value= "20"/>
	 
	 이름 :<jsp:getProperty property="name" name="person1"/> <br>
	 성별 :<jsp:getProperty property="gender" name="person1"/> <br>
	 나이 :<jsp:getProperty property="age" name="person1"/> <br>
	 
	 <h2>view-> view 데이터 넘기기</h2>
	 <form method="post" action = "02_personEnd.jsp">
	 	<table>
	 		<tr>
	 			<td>이름</td>
	 			<td><input type="text" name="name"></td>
	 		</tr>
	 		<tr>
		 		<td>성별</td>
		 		<td>
		 			<label for="man">남</label>
		 			<input type="radio" name="gender" id="man" value="남">
		 			<label for="woman">여</label>
		 			<input type="radio" name="gender" id="woman" value="여">
		 		</td>
	 		</tr>
	 		<tr>
	 			<td>나이</td>
	 			<td><input type="number" name="age"></td>
	 		</tr>
	 		<tr>
	 			<td colspan="2" align="center"><input type="submit" value="전송"></td>
	 		</tr>
	 	</table>
	 </form>
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
</body>
</html>