<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<script src="https://code.jquery.com/jquery-3.6.1.min.js"></script>
</head>
<body class="bg-light">
	<jsp:include page="../common/navbar.jsp"/>
	<div class="container">
		<main>
			<div class="py-5 text-center">
				<a href="${ contextPath }/home.do"><img class="d-block mx-auto mb-4" src="${ contextPath }/resources/image/spring.png" width="130"></a>
				<h2>UPDATE ATTACHMENT BOARD</h2>
			</div>

			<div style="margin-left: 350px; margin-right: 350px;">
				<form class="needs-validation" action="${ contextPath }/updateAttm.at" method="POST" id="attmForm" enctype="multipart/form-data">
					<input type="hidden" name="boardId" value="${ b.boardId }">
					<input type="hidden" name="page" value="${ page }">
					<div class="row g-3">
						<div class="col-12">
							<label for="boardTitle" class="form-label">TITLE</label>
							<input type="text" class="form-control" id="boardTitle" name="boardTitle" value="${ b.boardTitle }">
						</div>

						<div class="col-12">
							<div class="input-group">
					          <span class="input-group-text">CONTENT</span>
					          <textarea class="form-control" rows="10" name="boardContent" style="resize: none;">${ b.boardContent }</textarea>
					        </div>
						</div>
						
						<br><br><br><br><br>
						<div>
							<c:forEach items="${ list }" var="a">
								<h5>
									<a href="${ contextPath }/resources/uploadFiles/${ a.renameName }" download="${ a.originalName }">${ a.originalName }</a>
									<button type="button" class="btn btn-outline-dark btn-sm deleteAttm" id="delete-${ a.renameName }/${a.attmLevel}">삭제 OFF</button>
									<input type="hidden" name="deleteAttm" value="none"/>
								</h5>
							</c:forEach>
							
						</div>
						
						
						
						
						
						<!-- mb-3이라는 div가 늘어나기때문에 id를 주면 접근에 차질이 생깁니다. -> 스크립트보면 이해가능 -->
						<button type="button" class="w-25 btn btn-outline-success"id="addFile">+ 파일추가</button>
						<div id="fileArea">
							<div class="mb-3">
								<input type="file" class="form-control form-control-lg" name="file">
							</div>
						</div>
						
						<br><br><br><br><br>
						
						<button class="w-100 btn btn-success btn-lg" type="button" id="submitAttm">SUBMIT</button>
						<button class="w-100 btn btn-dark btn-lg" type="button" onclick="javascript:history.back();">BACK</button>
					</div>
				</form>
			</div>
		</main>
		
		<div class="modal fade" tabindex="-1" role="dialog" id="modalChoice">
			<div class="modal-dialog" role="document">
	    		<div class="modal-content rounded-3 shadow">
	      			<div class="modal-body p-4 text-center">
	        			<h3 class="mb-0">첨부파일이 삽입되지 않았습니다.</h3>
	        			<p class="mb-0">작성된 글은 일반 게시판으로 옮겨집니다.</p>
	      			</div>
	      			<div class="modal-footer flex-nowrap p-0">
	        			<button type="button" class="btn btn-lg btn-link fs-6 text-decoration-none col-6 m-0 rounded-0 border-end" id="moveBoard">
	        				<strong>네</strong>
	        			</button>
	        			<button type="button" class="btn btn-lg btn-link fs-6 text-decoration-none col-6 m-0 rounded-0" data-bs-dismiss="modal">아니오</button>
	      			</div>
	    		</div>
	  		</div>
		</div>


		<footer class="my-5 pt-5 text-muted text-center text-small"></footer>
	</div>
	
	<script> // 가져온 클래스의 이름을 확인해보면 구조를 알 수 있다. 어디로 어떻게 들어가는지 복기가능
		window.onload = () =>{
			const fileArea = document.querySelector("#fileArea");
			document.getElementById('addFile').addEventListener('click', () =>{
				const newDiv = document.createElement('div');
				newDiv.classList.add('mb-3'); // classList를 해줘야합니다. 그냥 class는 자바를 불러오기만해서
				newDiv.innerHTML = '<input type="file" class="form-control form-control-lg" name="file">';
				
				fileArea.append(newDiv);
			});
			
			const delBtns = document.getElementsByClassName('deleteAttm');
			for(const btn of delBtns){
				btn.addEventListener('click', function(){
					const nextHidden = this.nextElementSibling;
					if(nextHidden.value == 'none'){
						this.innerText = "삭제 ON";
						this.style.background="black";
						this.style.color="white";
						nextHidden.value= this.id.split('-')[1];
					}else{
						this.style.background = 'none';
						this.style.color = 'black';
						this.innerText ='삭제 OFF';
						nextHidden.value = 'none';
						
					}
				})
			}
			
			const form = document.getElementById('attmForm');
			document.getElementById('submitAttm').addEventListener('click', () =>{//서브밋 버튼을 클릭했을때
				const files = document.getElementsByName('file'); // 인풋타입의 파일들이 들어가있습니다.
				let isEmpty = true;
				for(const f of files){ //f에 files를 하나하나 돌려볼건데요
					if(f.value != ''){ // 만약에 하나라도 비어있으면 발동합니다. 개발자도구에서 열어보면 value=""인걸 확인할수있어요.
						isEmpty = false;
					}
				}
				
				let isAllRemove = true;
				for(const btn of delBtns){
					if(btn.innerText == '삭제 OFF'){
						isAllRemove = false;
					}
				}
				
				if(isEmpty && isAllRemove){ // isEmpty는 자체가 트루가 되면 들어옵니다
					$('#modalChoice').modal('show');	
				} else{
					form.submit();
				}
				
			});
			
			document.getElementById('moveBoard').addEventListener('click', () =>{
				form.submit();
			});
			
			
		}
	
	</script>
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
</body>
</html>