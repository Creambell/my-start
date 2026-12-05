package com.kh.spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;


// 시작 시 시큐리티 pw 제거
@SpringBootApplication(exclude= {SecurityAutoConfiguration.class})
public class Application {

	public static void main(String[] args) {
// 자바코드로 컨텍스트패스 설정하는 법
		//System.setProperty("server.servlet.context-path", "/sb");
		
		SpringApplication.run(Application.class, args);
	}

}
