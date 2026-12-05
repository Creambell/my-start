<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<script src="http://code.jquery.com/jquery-3.6.1.min.js"></script>
<meta charset="utf-8">
</head>
<body>
	<main>
		<jsp:include page="common/navbar.jsp"/>
		<div class="container py-4">
			<div class="p-5 mb-4 bg-light rounded-3">
				<div class="container-fluid py-5">
					<h1 class="display-5 fw-bold">Spring Framework</h1>
					<p class="col-md-8 fs-4">
						The Spring Framework provides a comprehensive programming and configuration model 
						for modern Java-based enterprise applications - on any kind of deployment platform.
					</p>
					
					<div>
						<table class = "table">
							<thead>
								<tr>	<!-- 메인화면에 보여줄 게시글들입니당 -->
									<th width="100px">글 번호</th>
									<th>글 제목</th>
									<th width="200px">작성자</th>
									<th width="200px">작성일자</th>
									<th width="100px">조회수</th>
								</tr>
							</thead>
							<tbody></tbody>
						</table>
					</div>
					
					
					<c:if test="${ empty loginUser }">
						<button class="btn btn-primary btn-lg" type="button" onclick="location.href='${contextPath}/loginView.me'">SIGN IN</button>
						<button class="btn btn-success btn-lg" type="button" onclick="location.href='${contextPath}/enroll.me'">SIGN UP</button>
						<button class="btn btn-warning btn-lg" type="button" onclick="location.href='${contextPath}/findIdPw.me'">FIND ID/PW</button>
					</c:if>
					<c:if test="${ !empty loginUser }">
						<br>
						<p class ="col-md fs-4 fw-bold">
							${ loginUser.nickName } 님 환영합니다 <!-- 의미있는 구현 한번 찾아보기 -->
							<button class="btn btn-success btn-lg" type="button" onclick="location.href='${contextPath}/myInfo.me'">My Page</button>
							<button class="btn btn-dark btn-lg" type="button" onclick="location.href='${contextPath}/logout.me'">LOGOUT</button>
						</p>
					</c:if>
				</div>
			</div>

			<div class="row align-items-md-stretch">
				<div class="col-md-6">
					<div class="h-100 p-5 text-bg-dark rounded-3">
						<h2>Standard Board</h2>
						<p>
							This is the general bulletin board. 
							You can view the entire post, view the details, write, modify and delete the post, and even implement the comment function in the post.
						</p>
						<button class="btn btn-outline-light" type="button" onclick="location.href='${contextPath}/list.bo'">GO TO BOARD</button>
					</div>
				</div>
				<div class="col-md-6">
					<div class="h-100 p-5 bg-light border rounded-3">
						<h2>Photo Board</h2>
						<p>
							This bulletin board allows you to add attachments such as photos to your post. 
							As you implement attachment functions, bulletin board functions become more colorful.
						</p>															<!-- location.href=""로 경로 설정이 가능하다. -->
						<button class="btn btn-outline-secondary" type="button" onclick="location.href='${contextPath}/list.at'">GO TO PHOTO</button>
					</div>
				</div>
			</div>

			<footer class="pt-3 mt-4 text-muted border-top"> &copy; 2022 </footer>
		</div>
	</main>
	
	<script>
		const topList = () =>{ // 애내 뭔지 모르겠음 탑리스트로 보내는건 알겠는데
			$.ajax({
				url: '${contextPath}/topList.bo',
				success: data =>{
					console.log(data); // 성공하면 개발자도구에서 Array로 5개 들어오는거 확인가능
					
					// 이 밑코드가 메인화면에서 게시판을 보이게합니다. 조회수 순으루다가
					const tbody = document.querySelector('tbody');
					tbody.innerHTML =''; //한번 비워줘야지 다음데이터 기입가능
					
					for(const b of data){
						const tr = document.createElement('tr');
						
						const idTd = document.createElement('td');
						idTd.innerText = b.boardId;
						const titleTd = document.createElement('td');
						titleTd.innerText = b.boardTitle;
						const writeTd = document.createElement('td');
						writeTd.innerText = b.nickName;
						const dateTd = document.createElement('td');
						dateTd.innerText = b.boardModifyDate;
						const countTd = document.createElement('td');
						countTd.innerText = b.boardCount;
						
						tr.append(idTd);
						tr.append(titleTd);
						tr.append(writeTd);
						tr.append(dateTd);
						tr.append(countTd);
						
						tbody.append(tr);
					}
				},
				error: data => console.log(data)
			});
			
		}
		// json으로 데이터만 가져왔지 실행은 안되서 써준코드
		window.onload = () =>{
			topList(); // 애는 그냥 보이게함
			
			// 실시간으로 보일수있게하기위해서 몇초뒤에 반복되고... 텀을 가지고 반복되게하는 setInterval
			/* setInterval(() =>{
				topList();
			} 1000); */
		}
	</script>
	
	
	
	
	
	
	
	
	
	
	
	
	
	
</body>
</html>
