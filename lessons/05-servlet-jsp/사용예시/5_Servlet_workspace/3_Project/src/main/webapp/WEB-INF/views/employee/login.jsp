<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
	#loginDiv{border: 1px solid black; margin: auto; margin-top: 150px; padding: 150px; width: 500px;}
	#loginDiv>label:hover{font-weight: bold; text-decoration: underline; cursor: pointer;}
	input{height: 30px;}
</style>
</head>
<body>
	<jsp:include page="../common/top.jsp"/>
	<form action="${ contextPath }/login.me" method="post" id="loginForm">
		<div align="center" id="loginDiv">
			<table>
				<tr>
					<td align="right"><label for="id">사원번호</label></td>
					<td><input type="text" name="id" id="id" size="25" autofocus></td>
				</tr>
				<tr>
					<td align="right"><label for="pwd">비밀번호</label></td>
					<td><input type="password" name="pwd" id="pwd" size="25"></td>
				</tr>
			</table>
			<br>
			<label onclick="doLoginLabel();">로그인</label>&nbsp;&nbsp;&nbsp;&nbsp;
			<label id="findIdPwdLabel">ID/PW 찾기</label>&nbsp;&nbsp;&nbsp;&nbsp;
		</div>
	</form>
	
	<script>
		const doLoginLabel = () =>{
			const id = document.getElementById('id'); 
[REDACTED: local credential or account setting]
			if(id.value.trim() == ''){ // 사용자한테 바로 받아올수있으면 밸류써도됌.찾아보셈
				alert('사원번호를 입력하세요.');
				id.focus(); //커서 이동
			} else if(pwd.value.trim() == ''){
				alert('비밀번호를 입력하세요.');
				pwd.focus();
			} else{
				document.getElementById('loginForm').submit();// 폼태그에서 가져온 값으로 바로 전송 가능하게 가져옴
						// 위에 값 다 충족하면 액션태그에 쓴 login.me로 보내집니다.
			}
		}
		
		window.onload = () =>{
[REDACTED: local credential or account setting]
			for(const input of inputIdPwd){
				input.addEventListener('keyup', (e) => {
					if(e.key == 'Enter'){ // '키보드누르기', e에 key는 뭘 눌렀는지 key: 로 알려줍니다 콘솔 찍어보기
						doLoginLabel(); // 로그인 코드로 엔터 눌렀을때 재검사합니다.
					}
				})
			}
		}
	</script>
	
	
	
	
	
	
	
	
	
</body>
</html>