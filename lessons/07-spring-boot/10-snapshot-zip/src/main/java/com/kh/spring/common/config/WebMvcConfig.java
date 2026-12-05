package com.kh.spring.common.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.kh.spring.common.interceptor.CheckAdminInterceptor;
import com.kh.spring.common.interceptor.CheckLoginInterceptor;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer{
	
	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
		registry.addResourceHandler("/**") // 매핑할 URI를 의미
				.addResourceLocations("file:///C:/uploadFiles/", "classpath:static/");	
	}
	
	
	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		registry.addInterceptor(new CheckLoginInterceptor())
				.addPathPatterns("/myInfo.me", "/editMyInfo.me", "/updateMember.me", "/deleteMember.me" , "/updatePassword.me" , "/deleteMember.me")
				.addPathPatterns("/*.bo","/*.at")
				.excludePathPatterns("/list.bo","/topList.bo","/list.at"); 
		
		registry.addInterceptor(new CheckAdminInterceptor())
				.addPathPatterns("/*.adm");
	}
	

}
