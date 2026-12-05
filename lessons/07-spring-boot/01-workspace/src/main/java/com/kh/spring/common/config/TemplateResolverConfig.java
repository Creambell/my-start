package com.kh.spring.common.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.thymeleaf.templatemode.TemplateMode;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;

@Configuration
public class TemplateResolverConfig {
	
	@Bean	//반환값을 bean으로 등록.
	public ClassLoaderTemplateResolver dotDoResolver() {
		ClassLoaderTemplateResolver dotDo = new ClassLoaderTemplateResolver();
	// 접두사
		dotDo.setPrefix("templates/views/");
	// 접미사
		dotDo.setSuffix(".html");
	// 
		dotDo.setTemplateMode(TemplateMode.HTML);
	//
		dotDo.setCharacterEncoding("UTF-8");
	// thymeleaf 새로고침 없이 적용하게 설정
		dotDo.setCacheable(false);
	// 
		dotDo.setOrder(1);
	//	없으면 첫번째만 읽음. resolver이 연쇄적으로 작동하게 함. (.bo 다음은 .at 이런 식으로)
		dotDo.setCheckExistence(true);
		
		return dotDo;
	}
	
	@Bean
	public ClassLoaderTemplateResolver dotMeResolver() {
		ClassLoaderTemplateResolver dotMe = new ClassLoaderTemplateResolver();
		dotMe.setPrefix("templates/views/member/");
		dotMe.setSuffix(".html");
		dotMe.setTemplateMode(TemplateMode.HTML);
		dotMe.setCharacterEncoding("UTF-8");
		dotMe.setCacheable(false);
		dotMe.setOrder(1);
		dotMe.setCheckExistence(true);
		return dotMe;
	}
	
	@Bean
	public ClassLoaderTemplateResolver dotBoResolver() {
		ClassLoaderTemplateResolver dotBo = new ClassLoaderTemplateResolver();
		dotBo.setPrefix("templates/views/board/");
		dotBo.setSuffix(".html");
		dotBo.setTemplateMode(TemplateMode.HTML);
		dotBo.setCharacterEncoding("UTF-8");
		dotBo.setCacheable(false);
		dotBo.setOrder(2);
		dotBo.setCheckExistence(true);
		
		return dotBo;
	}
	
	
	
	
	
	
	
	
	
	
}
