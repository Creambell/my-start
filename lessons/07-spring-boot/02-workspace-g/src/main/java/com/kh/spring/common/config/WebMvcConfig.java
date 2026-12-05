package com.kh.spring.common.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.kh.spring.common.interceptor.CheckAdminInterceptor;
import com.kh.spring.common.interceptor.CheckLoginInterceptor;

@Configuration                       // 이것을 상속받아야지만 사용가능
public class WebMvcConfig implements WebMvcConfigurer {

   @Override
   public void addResourceHandlers(ResourceHandlerRegistry registry) {
      registry.addResourceHandler("/**") // 매핑할 URI 설정(앞에 image를 붙일꺼면 /image/** 만 씀)
            .addResourceLocations("file:///C:/uploadFiles/", "classpath:static/"); // 자원에 대한 위치 
   }
   
   @Override // 인터셉터를 추가하는 것(등록)
   public void addInterceptors(InterceptorRegistry registry) {
      registry.addInterceptor(new CheckLoginInterceptor())// CheckLoginInterceptor를 등록
      		  .addPathPatterns("/myInfo.me","/editMyInfo.me","/updateMember.me", "/updatePassword.me","/deleteMember.me")
      		  .addPathPatterns("/*.bo", "/*.at")
      		  .excludePathPatterns("/list.bo", "/topList.bo", "/list.at"); 
      
      registry.addInterceptor(new CheckAdminInterceptor())
              .addPathPatterns("/*.adm");//관리자 관련 모든 URL
}
      
      /*
      <mvc:interceptor>
            <mvc:mapping path="/**"/>
            <mvc:exclude-mapping path="/list.bo"/>
            <mvc:exclude-mapping path="/topList.bo"/>
            <bean class="com.kh.spring.common.CheckLoginInterceptor" id="check"/>
         </mvc:interceptor>
         
         <mvc:interceptor>
           <mvc:mapping path="/myInfo.me"/>
           <mvc:mapping path="/editMyInfo.me"/>
           <mvc:mapping path="/updateMember.me"/>
           <mvc:mapping path="/updatePassword.me"/>
           <mvc:mapping path="/deleteMember.me"/>
           <bean id="check" class="com.kh.spring.common.CheckLoginInterceptor"/>
         </mvc:interceptor>
      
      <mvc:mapping path="/**"/>
         <mvc:exclude-mapping path="/list.at"/>
         <bean id="checkLogin" class="com.kh.spring.common.CheckLoginInterceptor"></bean>
      </mvc:interceptor>  
       
       */
   }

