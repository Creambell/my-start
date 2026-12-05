package com.kh.spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication(exclude = {SecurityAutoConfiguration.class}) // 이 클래스가 부트에서의 메인클래스 즉 실행해주는 전원버튼 클래스
public class Application { // @뒤에 (exclude)는 배제시키는것 지금 로그인떄문에 귀찮아서 잠시 배제시켜둠.

	public static void main(String[] args) {
		//System.setProperty("server.servlet.context-path", "sb");
		SpringApplication.run(Application.class, args);
	}

}
