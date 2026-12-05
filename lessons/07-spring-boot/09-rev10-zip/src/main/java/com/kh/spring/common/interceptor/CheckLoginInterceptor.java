package com.kh.spring.common.interceptor;

import org.springframework.web.servlet.HandlerInterceptor;

import com.kh.spring.member.model.vo.Member;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class CheckLoginInterceptor implements HandlerInterceptor {
	
	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)//변수 교체해도 영향x
			throws Exception {
		
		HttpSession session = request.getSession();
		Member loginUser = (Member)session.getAttribute("loginUser");
		
		if(loginUser == null) {
			String url = request.getRequestURI();
			String msg = null;
			if(url.contains("selectBoard.bo")||url.contains("selectAttm.at")) {
				msg = "로그인 후 이용하세요";
			}else {
				msg = "로그인 세션이 만료되어 로그인 화면으로 넘어갑니다";
			}
			
			response.setContentType("text/html; charset=UTF-8"); // response는 무슨 타입인 보내주어야함
			response.getWriter().write("<script> alert('"+ msg +"'); location.href='loginView.me';</script>");
			
			
			
			return false;//해당 조건에서는 리턴되지 않게 하기위해
		}
		
		
		return HandlerInterceptor.super.preHandle(request, response, handler); //true로 넘어가야 controller로 넘어감
	}
}
