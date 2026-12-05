<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style> .item{font-weight: bold;}</style>
</head>
<body>
	<%= request.getContextPath() %>
	<form action="<%= request.getContextPath() %>/myEL.do" method="post">
		<h2>개인정보 입력</h2>
		이름 : <input type="text" name="name" id="name"><br>
		성별 : <input type="radio" name="gender" value="남">남자
			  <input type="radio" name="gender" value="여">여자
			  <br>
		나이 : <input type="number" name="Age">
		
		<hr>
		
		<h2>당신이 가장 좋아하는 ____은?</h2>
		<span class="user">OOO</span>님이 가장 좋아하는 <span class="item">음료</span>는?
		<input type="text" name="beverage"><br>
		
		<span class="user">OOO</span>님이 가장 좋아하는 <span class="item">물건1</span>는?
		<input type="text" name="product"><br>
		
		<span class="user">OOO</span>님이 가장 좋아하는 <span class="item">물건2</span>는?
		<input type="text" name="product"><br>
		
		<span class="user">OOO</span>님이 가장 좋아하는 <span class="item">물건3</span>는?
		<input type="text" name="product"><br>
		
		<span class="user">OOO</span>님이 가장 좋아하는 <span class="item">책</span>는?
		<input type="text" name="book"><br>
		
		<span class="user">OOO</span>님이 가장 좋아하는 <span class="item">영화</span>는?
		<input type="text" name="movie"><br>
		
		<br>
		
		<input type ="submit" value="전송"/>
	</form>
	
	<script>
		window.onload = () =>{
			const name = document.getElementById('name');
			name.addEventListener('blur',function(){
				const user = document.getElementsByClassName('user');
				for(let i = 0; i< user.length; i++){
					user[i].innerText = this.value; // this를 window에서 써주면 전역변수가 되기때문에 function을 먼저 앞에 둬 this의 경로를 알게합니다.
				}
			})
		}
		
	
	</Script>
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
</body>
</html>