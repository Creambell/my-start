package com.kh.spring.common.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.thymeleaf.templatemode.TemplateMode;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;

@Configuration // 컨트롤러 서비스 레포지토리와 다르게 설정파일의 역할을 하는 클래스를 메모리에 올리기위해 객체화 빈으로 만들기 위해서 써줍니다.
public class TemplateResolverConfig {

	@Bean  // 내 반환값을 Bean으로 등록한다는 뜻
	public ClassLoaderTemplateResolver dotDoResolver() {
		ClassLoaderTemplateResolver dotDo = new ClassLoaderTemplateResolver();
		dotDo.setPrefix("templates/views/"); // prefix 접근사 붙이는곳
		dotDo.setSuffix(".html"); // 접니사 붙이는 곳
		dotDo.setTemplateMode(TemplateMode.HTML); // 내가 넘길곳이 어떤 템블릿을 갖고있냐는 뜻
		dotDo.setCharacterEncoding("UTF-8");
		dotDo.setCacheable(false); // 캐시 꺼서 닫았다 키는거 제거
		dotDo.setOrder(1); // 순서보기 1번째로 보기
		dotDo.setCheckExistence(true); // 여러개의 대한 설정을 만들면 이 친구가 읽습니다 .me .do .bo같은...
		
		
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
	
	
	
	
}
