package com.kh.spring.common.test;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

public class InterceptorTest implements HandlerInterceptor {
	
	private Logger logger = LoggerFactory.getLogger(InterceptorTest.class);
	
	
	
	
	// 1. 컨트롤러 들어가기전
	// 2. 컨트롤러 끝났을때
	// 3. 모든게 완료되었을때
	
	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		// DispatcherServlet이 Controller를 호출 하기 전에 수행 +false주면 안될거임
		logger.debug("================ START ===============");
		logger.debug(request.getRequestURI());
		return HandlerInterceptor.super.preHandle(request, response, handler);
	}
	
	@Override
	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
			ModelAndView modelAndView) throws Exception {
		// Controller에서 DispatcherServlet으로 리턴되는 순간에 수행 
		// 작업이 끝나면 ModelAndView에 값이 담겨옵니다. 이후 담겨진값으로 작업가능
		logger.debug("--------------- view ----------------");
		if(modelAndView != null) {
			logger.debug(modelAndView.getModel().toString());
			logger.debug(modelAndView.getViewName());
		}
		//HandlerInterceptor.super.postHandle(request, response, handler, modelAndView);
	}
	
	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex)
			throws Exception {
		// 뷰에서 모든 작업이 완료된 후 수행 + ex들어간 값이 보여요? 예외처리가능
		logger.debug("================= END =================");
		
		//HandlerInterceptor.super.afterCompletion(request, response, handler, ex);
	}
	
	
	
	
	
	
	
	
	
	
	
}
