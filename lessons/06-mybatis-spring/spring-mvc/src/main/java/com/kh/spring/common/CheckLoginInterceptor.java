package com.kh.spring.common;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.servlet.HandlerInterceptor;

import com.kh.spring.member.model.vo.Member;

public class CheckLoginInterceptor implements HandlerInterceptor {
	
	// 로그인정보를 체크하고 와야하기때문에 정보받기전인 preHandle을 사용 ->InterceptorTest.java참고
	@Override //Override이기때문에 인자에 추가할 수 없다. 부모하고 똑같은 제목이여야하기때문에 /접근제한자는 변경 O
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		// 로그인정보를 체크할려면 로그인정보를 가져와야해요. 그에 대한 코드
		HttpSession session = request.getSession();
		Member loginUser = (Member)session.getAttribute("loginUser");
		
		if(loginUser == null) {
			String url = request.getRequestURI();
			
			String msg = null;
			if(url.contains("selectBoard.bo") || url.contains("selectAttm.at")) {
				//contains는 ~~가 포함되어있으면입니다.
				msg = "로그인 후 이용하세요";
			} else {
				msg = " 로그인 세션이 만료되어 로그인 화면으로 넘어갑니다";
			}
			
			session.setAttribute("msg", msg); // 리퀘스트에 담으면 할떄마다 요청해야하지만 세션에 담으면 한 브라우저내에서 사용이 가능하다.
			response.sendRedirect("loginView.me"); // <-애는 맵핑보면 어차피 login.jsp로 넘어가서 거기서 스크립트작성합니다.
			// msg는 한번만 사용할것이라서 세션과 어울리지않지만 sendRedirect떄문에 어쩔 수 없이 사용한다.
			// 그래서 loginView의 스크립트에서 리무브 시킵니다.
			// 여기서 sednRedirect는 req,resp을 새로 만들기때문에 req를 쓰는게 의미없다.
			// 눌러보면 로그인외에 board나 attm의 상세보기를 들어가면 alert이 뜬후에 login.me로 보내버립니다.
			return false; // 여기서 반환값은 무조건 true여서 여기서 안넘어가게 막아줘야합니다.
		}
		
		
		
		return HandlerInterceptor.super.preHandle(request, response, handler);
	} // 리턴하고 나온값은 무조건 true를 반환합니다.
	
}
