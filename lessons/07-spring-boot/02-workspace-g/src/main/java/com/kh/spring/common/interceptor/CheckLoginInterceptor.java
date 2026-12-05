package com.kh.spring.common.interceptor;

import org.springframework.web.servlet.HandlerInterceptor;

import com.kh.spring.member.model.vo.Member;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class CheckLoginInterceptor implements HandlerInterceptor {
	@Override //유일하게 반환타입이 boolean 매개변수는 수정할 수 없다 다만 변수명은 수정 가능
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		
		HttpSession session = request.getSession();
		Member loginUser = (Member)session.getAttribute("loginUser");
		
		if(loginUser == null) {
			String url = request.getRequestURI();
			
			String msg = null;
			if(url.contains("selectBoard.bo") || url.contains("selectAttm.at")) {
				msg = "로그인 후 이용하세요";
			}else {
				msg = "로그인 세션이 만료되어 로그인 화면으로 넘어갑니다";
			}
			
			response.setContentType("text/html; charset=UTF-8");
			response.getWriter().write("<script>alert('"+ msg +"'); location.href='loginView.me';</script>");
			
			
			
			
			return false;
		}
		
		
		
		return HandlerInterceptor.super.preHandle(request, response, handler);
	}
}
