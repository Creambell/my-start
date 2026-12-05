<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<script src="https://code.jquery.com/jquery-3.6.1.min.js"></script>
<title>Insert title here</title>
</head>
<body class="bg-light">
	<jsp:include page="../common/navbar.jsp"/>
	<div class="container">
		<main>
			<div class="py-5 text-center">
				<a href="${ contextPath }/home.do"><img class="d-block mx-auto mb-4" src="${ contextPath }/resources/image/spring.png" width="130"></a>
				<h2>BOARD DETAIL</h2>
			</div>

			<div style="margin-left: 350px; margin-right: 350px;">
				<form class="needs-validation" method="POST" id="detailForm">
					<input type="hidden" value="${ b.boardId }" name="boardId"/>
					<input type="hidden" value="${ page }" name="page"/>
					<div class="row g-3">
						<div class="col-12">
							<label for="boardTitle" class="form-label">TITLE</label>
							<br>${ b.boardTitle }
						</div>

						<div class="col-12">
							<div class="input-group">
					          <span class="input-group-text">CONTENT</span>
					          <textarea class="form-control" rows="10" name="boardContent" style="resize: none;" readonly>${ b.boardContent }</textarea>
					        </div>
						</div>
						
						<br><br><br><br><br>
						
						<c:if test="${ loginUser.id eq b.boardWriter }">
							<button class="w-100 btn btn-success btn-lg" type="button" id="updateForm">UPDATE</button>
							<button class="w-100 btn btn-secondary btn-lg" type="button" id="deleteModal">DELETE</button>
						</c:if>
						<button class="w-100 btn btn-dark btn-lg" type="button" onclick="javascript:history.back();">BACK</button>
						<button class="w-100 btn btn-dark btn-lg" type="button" onclick="location.href='${contextPath}/list.bo?page='+${page}">GO TO LIST</button>
					</div>
					<br>
					<div class="input-group">
						<span class="input-group-text">REPLY<br>CONTENT</span>
						<textarea class="form-control" rows="3" id="replyContent" style="resize: none;"></textarea>
						<button class="btn btn-outline-success btn-lg" id="replySubmit" type="button" <c:if test="${ empty loginUser }">disabled</c:if>>SUBMIT</button>
					</div>
					<br>
					<table class="table">
						<thead>
							<tr>
								<th width="130px">작성자</th>
								<th>작성내용</th>
								<th width="130px">작성일자</th>
								<th width="65px"></th>
							</tr>
						</thead>
						<tbody>
							<c:forEach items="${ list }" var="r">
								<tr>
									<td>${ r.nickName }</td>
									<td>${ r.replyContent }</td>
									<td>${ r.replyModifyDate }</td>
									<td>
										<input type='hidden' value="${ r.replyId }" name="replyId">
										<c:if test="${ r.replyWriter eq loginUser.id }">
											<span class="updel">
												<svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-pencil" viewBox="0 0 16 16"><path d="M12.146.146a.5.5 0 0 1 .708 0l3 3a.5.5 0 0 1 0 .708l-10 10a.5.5 0 0 1-.168.11l-5 2a.5.5 0 0 1-.65-.65l2-5a.5.5 0 0 1 .11-.168l10-10zM11.207 2.5 13.5 4.793 14.793 3.5 12.5 1.207zm1.586 3L10.5 3.207 4 9.707V10h.5a.5.5 0 0 1 .5.5v.5h.5a.5.5 0 0 1 .5.5v.5h.293zm-9.761 5.175-.106.106-1.528 3.821 3.821-1.528.106-.106A.5.5 0 0 1 5 12.5V12h-.5a.5.5 0 0 1-.5-.5V11h-.5a.5.5 0 0 1-.468-.325z"/></svg>
											</span> 
											&nbsp;
​											<span class="updel">
												<svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-trash3" viewBox="0 0 16 16"><path d="M6.5 1h3a.5.5 0 0 1 .5.5v1H6v-1a.5.5 0 0 1 .5-.5M11 2.5v-1A1.5 1.5 0 0 0 9.5 0h-3A1.5 1.5 0 0 0 5 1.5v1H2.506a.58.58 0 0 0-.01 0H1.5a.5.5 0 0 0 0 1h.538l.853 10.66A2 2 0 0 0 4.885 16h6.23a2 2 0 0 0 1.994-1.84l.853-10.66h.538a.5.5 0 0 0 0-1h-.995a.59.59 0 0 0-.01 0zm1.958 1-.846 10.58a1 1 0 0 1-.997.92h-6.23a1 1 0 0 1-.997-.92L3.042 3.5zm-7.487 1a.5.5 0 0 1 .528.47l.5 8.5a.5.5 0 0 1-.998.06L5 5.03a.5.5 0 0 1 .47-.53Zm5.058 0a.5.5 0 0 1 .47.53l-.5 8.5a.5.5 0 1 1-.998-.06l.5-8.5a.5.5 0 0 1 .528-.47ZM8 4.5a.5.5 0 0 1 .5.5v8.5a.5.5 0 0 1-1 0V5a.5.5 0 0 1 .5-.5"/></svg>
											</span> 
										</c:if>
										<input type="hidden" value="${ r.replyContent }" id="replyContent">
									</td>
								</tr>
							</c:forEach>
						</tbody>
					</table>
				</form>
			</div>
		</main>
		
		<div class="modal fade" tabindex="-1" role="dialog" id="modalChoice">
			<div class="modal-dialog" role="document">
	    		<div class="modal-content rounded-3 shadow">
	      			<div class="modal-body p-4 text-center">
	        			<h3 class="mb-0">정말로 삭제하시겠습니까?</h3>
	        			<p class="mb-0">삭제 후 게시글은 복구할 수 없습니다.</p>
	      			</div>
	      			<div class="modal-footer flex-nowrap p-0">
	        			<button type="button" class="btn btn-lg btn-link fs-6 text-decoration-none col-6 m-0 rounded-0 border-end" id="delete">
	        				<strong>네</strong>
	        			</button>
	        			<button type="button" class="btn btn-lg btn-link fs-6 text-decoration-none col-6 m-0 rounded-0" data-bs-dismiss="modal">아니오</button>
	      			</div>
	    		</div>
	  		</div>
		</div>

		<footer class="my-5 pt-5 text-muted text-center text-small"></footer>
	</div>
	
	<script>
		window.onload = () =>{
			const upd = document.getElementById('updateForm');
			const form = document.getElementById('detailForm');
			if(upd != null){
				upd.addEventListener('click', () =>{
					form.action = '${contextPath}/updateForm.bo';
					form.submit();
				});
			}
			if(document.getElementById('deleteModal') != null){
				document.getElementById('deleteModal').addEventListener("click", () =>{
					$('#modalChoice').modal('show');
				});
			}
			
			document.getElementById('delete').addEventListener('click', () =>{
				form.action = '${contextPath}/delete.bo';
				form.submit();
			});
			
			// 댓글 쓰기 코드
			document.getElementById('replySubmit').addEventListener('click', () =>{
				$.ajax({
					url: '${contextPath}/insertReply.bo',
					data: {replyContent:document.getElementById('replyContent').value, refBoardId:${b.boardId}, replyWriter:'${loginUser.id}'},
					//dataType: 'json', // 받는타입을 json으로 변경해서 콘솔에보면 스트링이 아닌 json으로 넘어왔다.
					dataType: 'json', // 프론트와 백단 둘다 처리해주는게 보통이다.
					success: (data) => {
						console.log(data)
						const tbody = document.querySelector('tbody');
						tbody.innerHTML=''; // 기존에 있던것들이 안들어가게 한번 비워줍니다.
						for(const r of data){
							const tr = document.createElement('tr');
							
							const writerTd = document.createElement('td');
							writerTd.innerText = r.nameNick; // 컨트롤러에 키가 nameNick인걸 가져옵니다. put한 키
							const contentTd = document.createElement('td');
							contentTd.innerText = r.replyContent;
							const dateTd = document.createElement('td');
							dateTd.innerText = r.replyModifyDate;
							
							const iconTd = document.createElement('td');
		                     if(r.replyWriter == '${loginUser.id}'){
		                        iconTd.innerHTML = '<input type="hidden" value="' +  r.replyId + '" name="replyId"><span class="updel"><svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-pencil" viewBox="0 0 16 16"><path d="M12.146.146a.5.5 0 0 1 .708 0l3 3a.5.5 0 0 1 0 .708l-10 10a.5.5 0 0 1-.168.11l-5 2a.5.5 0 0 1-.65-.65l2-5a.5.5 0 0 1 .11-.168l10-10zM11.207 2.5 13.5 4.793 14.793 3.5 12.5 1.207zm1.586 3L10.5 3.207 4 9.707V10h.5a.5.5 0 0 1 .5.5v.5h.5a.5.5 0 0 1 .5.5v.5h.293zm-9.761 5.175-.106.106-1.528 3.821 3.821-1.528.106-.106A.5.5 0 0 1 5 12.5V12h-.5a.5.5 0 0 1-.5-.5V11h-.5a.5.5 0 0 1-.468-.325z"/></svg></span> &nbsp; <span class="updel"><svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-trash3" viewBox="0 0 16 16"><path d="M6.5 1h3a.5.5 0 0 1 .5.5v1H6v-1a.5.5 0 0 1 .5-.5M11 2.5v-1A1.5 1.5 0 0 0 9.5 0h-3A1.5 1.5 0 0 0 5 1.5v1H2.506a.58.58 0 0 0-.01 0H1.5a.5.5 0 0 0 0 1h.538l.853 10.66A2 2 0 0 0 4.885 16h6.23a2 2 0 0 0 1.994-1.84l.853-10.66h.538a.5.5 0 0 0 0-1h-.995a.59.59 0 0 0-.01 0zm1.958 1-.846 10.58a1 1 0 0 1-.997.92h-6.23a1 1 0 0 1-.997-.92L3.042 3.5zm-7.487 1a.5.5 0 0 1 .528.47l.5 8.5a.5.5 0 0 1-.998.06L5 5.03a.5.5 0 0 1 .47-.53Zm5.058 0a.5.5 0 0 1 .47.53l-.5 8.5a.5.5 0 1 1-.998-.06l.5-8.5a.5.5 0 0 1 .528-.47ZM8 4.5a.5.5 0 0 1 .5.5v8.5a.5.5 0 0 1-1 0V5a.5.5 0 0 1 .5-.5"/></svg></span><input type="hidden" value="' + r.replyContent + '" id="replyContent">';
							/* 한줄씩 붙여넣기에 오류가 생겨서 따로 주석처리
							<input type='hidden' value="${ r.replyId }" name="replyId">
									<span class="updel">
										<svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-pencil" viewBox="0 0 16 16"><path d="M12.146.146a.5.5 0 0 1 .708 0l3 3a.5.5 0 0 1 0 .708l-10 10a.5.5 0 0 1-.168.11l-5 2a.5.5 0 0 1-.65-.65l2-5a.5.5 0 0 1 .11-.168l10-10zM11.207 2.5 13.5 4.793 14.793 3.5 12.5 1.207zm1.586 3L10.5 3.207 4 9.707V10h.5a.5.5 0 0 1 .5.5v.5h.5a.5.5 0 0 1 .5.5v.5h.293zm-9.761 5.175-.106.106-1.528 3.821 3.821-1.528.106-.106A.5.5 0 0 1 5 12.5V12h-.5a.5.5 0 0 1-.5-.5V11h-.5a.5.5 0 0 1-.468-.325z"/></svg>
									</span> 
									&nbsp;
									​<span class="updel">
										<svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-trash3" viewBox="0 0 16 16"><path d="M6.5 1h3a.5.5 0 0 1 .5.5v1H6v-1a.5.5 0 0 1 .5-.5M11 2.5v-1A1.5 1.5 0 0 0 9.5 0h-3A1.5 1.5 0 0 0 5 1.5v1H2.506a.58.58 0 0 0-.01 0H1.5a.5.5 0 0 0 0 1h.538l.853 10.66A2 2 0 0 0 4.885 16h6.23a2 2 0 0 0 1.994-1.84l.853-10.66h.538a.5.5 0 0 0 0-1h-.995a.59.59 0 0 0-.01 0zm1.958 1-.846 10.58a1 1 0 0 1-.997.92h-6.23a1 1 0 0 1-.997-.92L3.042 3.5zm-7.487 1a.5.5 0 0 1 .528.47l.5 8.5a.5.5 0 0 1-.998.06L5 5.03a.5.5 0 0 1 .47-.53Zm5.058 0a.5.5 0 0 1 .47.53l-.5 8.5a.5.5 0 1 1-.998-.06l.5-8.5a.5.5 0 0 1 .528-.47ZM8 4.5a.5.5 0 0 1 .5.5v8.5a.5.5 0 0 1-1 0V5a.5.5 0 0 1 .5-.5"/></svg>
									</span> 
								<input type="hidden" value="${ r.replyContent }" id="replyContent">	
							 */
							 }
							
							tr.append(writerTd);
							tr.append(contentTd);
							tr.append(dateTd);
							tr.append(iconTd);
							
							tbody.append(tr); // 댓글 내용 받기 포문
						}
						// 댓글 입력시 댓글창 비워지고 동기화
						document.getElementById('replyContent').value='';
						
					},
					error: data => console.log(data)
				});
			});
			
			const tbody = document.querySelector('tbody');
			tbody.addEventListener('mouseover', (e) =>{
				const eventTarget= e.target;
				const targetTagName = eventTarget.tagName.toLowerCase();
				switch(targetTagName){
				case 'span': case 'svg': case 'path':
					eventTarget.style.cursor='pointer'; // 마우스포인터활성화 표시이므로 마우스아웃에서는 제거했습니다.
					if(targetTagName == 'path'){ // svg였는데 path로 하지않으면 오류가 납니다.
						eventTarget.setAttribute('fill', "rgb(109,179,63)"); // file 에 rgb여야합니다.
					} else{
						eventTarget.querySelector('path').setAttribute('fill', "rgb(109,179,63)");
					}
					
				}
			});
			
			tbody.addEventListener('mouseout', e => {
				const eventTarget= e.target;
				const targetTagName = eventTarget.tagName.toLowerCase();
				switch(targetTagName){
				case 'span': case 'svg': case 'path':
					if(targetTagName == 'path'){
						eventTarget.setAttribute('fill', "currentColor");
						//console.log(targetTagName) 잘되는거 확인 마우스 오버/아웃의 기능을 확인할 수 있음
					} else{
						eventTarget.querySelector('path').setAttribute('fill', "currentColor");
					}
				}
			});
			
			tbody.addEventListener('click', e =>{
				const eventTarget = e.target;
				const targetTagName = eventTarget.tagName.toLowerCase();
				let targetSVG = null;
				switch(targetTagName){
				case 'span': targetSVG = eventTarget.children[0]; break;
				case 'svg' : targetSVG = eventTarget; break;
				case 'path' : targetSVG = eventTarget.parentElement; break;
				}
				
				const myTd = targetSVG.parentElement.parentElement;
				const replyId = myTd.children[0].value;
				const contentTd = myTd.parentElement.children[1];
				
				console.log(targetSVG)
				if(targetSVG != null){
					if(targetSVG.className.baseVal.includes('pencil')){ // 클래스이름은 무조건 배열로 반환
						if(document.getElementsByClassName('bi-check-lg').length > 0){
							changePencilTrash();
						}
						
						contentTd.innerHTML = '<textarea rows = "2" cols="30" style="resize:none">' + contentTd.innerText + '</textarea>';
						myTd.children[1].innerHTML = '<svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-check-lg" viewBox="0 0 16 16"><path d="M12.736 3.97a.733.733 0 0 1 1.047 0c.286.289.29.756.01 1.05L7.88 12.01a.733.733 0 0 1-1.065.02L3.217 8.384a.757.757 0 0 1 0-1.06.733.733 0 0 1 1.047 0l3.052 3.093 5.4-6.425a.247.247 0 0 1 .02-.022"/></svg> ';
						myTd.children[2].innerHTML = '<svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-x-lg" viewBox="0 0 16 16"><path d="M2.146 2.854a.5.5 0 1 1 .708-.708L8 7.293l5.146-5.147a.5.5 0 0 1 .708.708L8.707 8l5.147 5.146a.5.5 0 0 1-.708.708L8 8.707l-5.146 5.147a.5.5 0 0 1-.708-.708L7.293 8z"/></svg> ';
						
						//console.log('pencil')
					} else if(targetSVG.className.baseVal.includes('trash')){
						if(confirm('정말 삭제하시겠습니까?')){
							$.ajax({
								url: '${contextPath}/deleteReply.bo',
								data: {rId:replyId},
								success: data => {
									console.log(data);
									if(data == 'success'){
										myTd.parentElement.remove();
									} else{
										alert('댓글 삭제 중 오류가 발생했습니다.');
									}
								},
								error: data => console.log(data)
							});
						}
					} else if(targetSVG.className.baseVal.includes('check')){
						$.ajax({
							url:"${contextPath}/updateReply.bo",
							data: {replyId:replyId, replyContent:contentTd.children[0].value},
							success: data => {
								//console.log(data);
								if(data == 'success'){ // changePencilTrash에서 많은것을 가져옵니다. 구조 한번 확인
									changePencilTrash(contentTd.children[0].value); // 여기까지 쓰면 수정해도 수정은 가능하되, 수정전 밸류가 보인다. 이후 매개변수추가로 수정
								} else{
									alert('댓글 수정 중 오류가 발생했습니다.');
								}
							},
							error: data => console.log(data)
						});
					} else if(targetSVG.className.baseVal.includes('x')){
						changePencilTrash(); 
					}
				}
			});
		}
		// 댓글 수정 및 삭제
		const changePencilTrash = (type) =>{
			const beforeCheck = document.getElementsByClassName('bi-check-lg')[0]; // 이전에 있던 체크 아이콘
			const beforeCheckSpan = beforeCheck.parentElement; // 이전에 있던 check Icon을 감싸는 span
			const beforeXSpan = beforeCheckSpan.nextElementSibling; // 이전에 있던 체크 아이콘을 감싸는 span의 다음 span(x의 span)
			const beforeTd = beforeCheckSpan.parentElement; // check와 x를 감싸고 있던 td
			const beforeId = beforeTd.children[0].value; // 이전에 클릭했던 댓글 번호
			const beforeContent = beforeTd.children[3].value; // 이전에 클릭했던 댓글 내용
			const beforeContentTd = beforeTd.parentElement.children[1]; // 콘텐츠가 들어가 있는 td까지 접속
			
			// 부트스트랩의 span까지 복사하면 td에 span안 span이 하나 더 생성되기떄문에 구조가 이상해진다.
			beforeCheckSpan.innerHTML = '<svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-pencil" viewBox="0 0 16 16"><path d="M12.146.146a.5.5 0 0 1 .708 0l3 3a.5.5 0 0 1 0 .708l-10 10a.5.5 0 0 1-.168.11l-5 2a.5.5 0 0 1-.65-.65l2-5a.5.5 0 0 1 .11-.168l10-10zM11.207 2.5 13.5 4.793 14.793 3.5 12.5 1.207zm1.586 3L10.5 3.207 4 9.707V10h.5a.5.5 0 0 1 .5.5v.5h.5a.5.5 0 0 1 .5.5v.5h.293zm-9.761 5.175-.106.106-1.528 3.821 3.821-1.528.106-.106A.5.5 0 0 1 5 12.5V12h-.5a.5.5 0 0 1-.5-.5V11h-.5a.5.5 0 0 1-.468-.325z"/></svg> ';
			beforeXSpan.innerHTML = '<svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-trash3" viewBox="0 0 16 16"><path d="M6.5 1h3a.5.5 0 0 1 .5.5v1H6v-1a.5.5 0 0 1 .5-.5M11 2.5v-1A1.5 1.5 0 0 0 9.5 0h-3A1.5 1.5 0 0 0 5 1.5v1H2.506a.58.58 0 0 0-.01 0H1.5a.5.5 0 0 0 0 1h.538l.853 10.66A2 2 0 0 0 4.885 16h6.23a2 2 0 0 0 1.994-1.84l.853-10.66h.538a.5.5 0 0 0 0-1h-.995a.59.59 0 0 0-.01 0zm1.958 1-.846 10.58a1 1 0 0 1-.997.92h-6.23a1 1 0 0 1-.997-.92L3.042 3.5zm-7.487 1a.5.5 0 0 1 .528.47l.5 8.5a.5.5 0 0 1-.998.06L5 5.03a.5.5 0 0 1 .47-.53Zm5.058 0a.5.5 0 0 1 .47.53l-.5 8.5a.5.5 0 1 1-.998-.06l.5-8.5a.5.5 0 0 1 .528-.47ZM8 4.5a.5.5 0 0 1 .5.5v8.5a.5.5 0 0 1-1 0V5a.5.5 0 0 1 .5-.5"/></svg> ';
			
			if(type == undefined){
				beforeContentTd.innerHTML = beforeContent;
			} else{
				beforeContentTd.innerHTML = type;
				beforeTd.children[3].value = type; // beforeContent에 들어가는 변수의 타입만 변경한거지 실제로 이 코드의 타입을 변경한게 아니다.
			}
		}
	</script>
</body>
</html>