package com.kh.spring.member.controller;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

import com.kh.spring.member.exception.MemberException;
import com.kh.spring.member.model.service.MemberService;
import com.kh.spring.member.model.vo.Member;

import jakarta.servlet.http.HttpSession;

@SessionAttributes("loginUser")
@Controller
public class MemberController {
	
	@Autowired
	MemberService mService;
	
	@Autowired
	private BCryptPasswordEncoder bcrypt;
	
	private Logger logger = LoggerFactory.getLogger(MemberController.class);
	
	@GetMapping("loginView.me")
	public String moveLoginView() {
		return "login";
	}
	
	// 로그인
	@PostMapping("login.me")
	public String login(@ModelAttribute Member m, Model model, @RequestParam("beforeURL") String beforeURL) {
		Member loginUser = mService.login(m);
		
		if(bcrypt.matches(m.getPwd(), loginUser.getPwd())) {
			model.addAttribute("loginUser", loginUser);
			
			if(loginUser.getIsAdmin().equals("N")) {
				// 로그 추가
				logger.info(loginUser.getId());
				return "redirect:" + beforeURL;
			}else {
				return "redirect:admin.adm";
			}
		} else {
			throw new MemberException("로그인을 실패하였습니다.");
		}
	}
	
	// 로그아웃
	@GetMapping("logout.me")
	public String logout(SessionStatus status) {
		status.setComplete();
		return "redirect:home.do";
	}
	
	// 회원가입 페이지 이동
	@GetMapping("enroll.me")
	public String enroll() {
		return "enroll";
	}
	
	//회원가입
	
	@PostMapping("insertMember.me")
	public String insertMember(@ModelAttribute Member m, 
							   @RequestParam("emailId") String emailId, 
							   @RequestParam("emailDomain")String emailDomain){
		String email = null;
		if(!emailId.equals("")) {
			email = emailId + "@" + emailDomain;
		}
		m.setEmail(email);
		
		m.setPwd(bcrypt.encode(m.getPwd()));
		
		System.out.println(m);
		
		int result = mService.insertMember(m);
		if(result > 0) {
			return "redirect:home.do";
		}else {
			throw new MemberException("");
		}
	}
	
	// 아이디 중복 체크
	@GetMapping("checkId.me") 
	 public void checkId(@RequestParam("id") String id, PrintWriter out) {
		 int count = mService.checkId(id);
		 String result = count == 0 ? "yes" : "no";
		 out.print(result);
	 }
	
	// 닉네임 중복 체크
	@GetMapping("checkNickName.me")
	 @ResponseBody // 컨트롤러에서 데이터를 직접 클라이언트(브라우저 등)에 반환할 때 사용하는 어노테이션
	 public String checkNickName(@RequestParam("nickName") String nickName) {
		 int count = mService.checkNickName(nickName);
		 // view resolver에서 데이터를 가져가 경로로 바꿔버
		 return count == 0 ? "yes" : "no";
	 }
	
	//내정보 보기
	@GetMapping("myInfo.me")
	public String myInfo(Model model, HttpSession session) {
		 String id = ((Member)session.getAttribute("loginUser")).getId();
		 ArrayList<HashMap<String,Object>> list = mService.selectMyList(id);
		 model.addAttribute("list", list);
		 return "myInfo";
	 }
	
	//내정보 수정 페이지
	 @GetMapping("editMyInfo.me")
	 public String editMyInfo() {
		 return "edit";
	 }
	 
	 //내정보 수정
	 @PostMapping("updateMember.me")  
	  public String updateMember(@ModelAttribute Member m, @RequestParam("emailId") String emailId, @RequestParam("emailDomain") String emailDomain, Model model) {
		 String email = null;
		 if(!emailId.trim().equals("")) {
			 email = emailId + "@" + emailDomain;
		 }
		 m.setEmail(email);
		 
		 int result = mService.updateMember(m);
		 if(result > 0) {
			 model.addAttribute("loginUser",mService.login(m));
			 return "redirect:myInfo.me";
		 }else {
			 throw new MemberException("회원수정을 실패하였습니다");
		 }
	 }
	 
	 //비밀번호 수정
	 @PostMapping("updatePassword.me")
	 public String updatePassword(@RequestParam("currentPwd") String currentPwd, @RequestParam("newPwd") String newPwd, Model model) {
		 Member m = (Member)model.getAttribute("loginUser");
		 if(bcrypt.matches(currentPwd, m.getPwd())) {
			 HashMap<String, String> map = new HashMap<String, String>();
			 map.put("id", m.getId());
			 map.put("newPwd", bcrypt.encode(newPwd));
			 
			 int result = mService.updatePassword(map);
			 if(result > 0) {
				 model.addAttribute("loginUser", mService.login(m));
				 return "redirect:home.do";
			 }else {
				 throw new MemberException("비밀번호 수정을 실패하였습니다.");
			 }
		 }else {
			 throw new MemberException("비밀번호 수정을 실패하였습니다.");
		 } 
		
	 }	   
	
	 //회원 탈퇴
	 @GetMapping("deleteMember.me")
	 public String deleteMember(Model model) {
		 String id = ((Member)model.getAttribute("loginUser")).getId();
		 int result = mService.deleteMember(id);
		 if(result > 0) {
			 return "redirect:logout.me";
		 }else {
			 throw new MemberException("회원 탈퇴를 실패했습니다.");
		 }
	 }
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
}
