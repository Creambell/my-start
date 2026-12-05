package com.kh.spring.member.controller;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;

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

import com.kh.spring.member.model.exception.MemberException;
import com.kh.spring.member.model.service.MemberService;
import com.kh.spring.member.model.vo.Member;

import jakarta.servlet.http.HttpSession;

@SessionAttributes("loginUser")

@Controller
public class MemberController{
	
	@Autowired
	private MemberService mService;

	@Autowired
	private BCryptPasswordEncoder bcrypt;
	
	@GetMapping("loginView.me")
	public String moveLoginView(){
		return "login";
	}
	
	@PostMapping("login.me")
	public String login(@ModelAttribute Member m, Model model) {
		Member loginUser = mService.login(m);
		
		if(bcrypt.matches(m.getPwd(), loginUser.getPwd())) {
			model.addAttribute("loginUser", loginUser);
			return "redirect:home.do";
		}else {
			throw new MemberException("로그인 실패.");
		}
	}

	@GetMapping("logout.me")
	public String logout(SessionStatus status) {
		status.setComplete();
		return "redirect:home.do";
	}
	
	@GetMapping("enroll.me")
	public String enrollView() {
		return "enroll";
	}
	
	@PostMapping("insertMember.me")
	public String insertMember(@ModelAttribute Member m,
			@RequestParam("emailId") String emailId,
			@RequestParam("emailDomain") String emailDomain) {

		String email = null;
		if (!emailId.equals("")) {
			email = emailId + "@" + emailDomain;
		}
		m.setEmail(email);
		m.setPwd(bcrypt.encode(m.getPwd()));

		int result = mService.insertMember(m);
		if (result > 0) {
			return "redirect:home.do";
		} else {
			throw new MemberException("회원가입 실패");
		}
	}
	
	@GetMapping("checkId.me")		  
	public void checkId(@RequestParam("id") String id, PrintWriter out) {
		int count = mService.checkId(id);
		String result = count == 0 ? "yes" : "no"; 
		out.print(result);
	}
	
	@GetMapping("checkNickName.me")
	@ResponseBody 
	public String checkNickName(@RequestParam("nickName")String nickName) {  
		int count = mService.checkNickName(nickName);
		return count == 0 ? "yes" : "no";			 
	}

	
	
	@GetMapping("myInfo.me") 
	public String myInfo(Model model, HttpSession session) {
		String id = ((Member)session.getAttribute("loginUser")).getId();
		ArrayList<HashMap<String, Object>> list = mService.selectMyList(id);
		model.addAttribute("list", list);
		return "myInfo";
	}
	
	@GetMapping("editMyInfo.me")
	public String editMyInfo() {
		return "edit";
	}
	
	@PostMapping("updatePassword.me")
	public String updatePassword(@RequestParam("currentPwd") String currentPwd, @RequestParam("newPwd")String newPwd, Model model) {
		Member m = (Member)model.getAttribute("loginUser"); 
		if(bcrypt.matches(currentPwd, m.getPwd())) {
			HashMap<String, String> map = new HashMap<String, String>();
			map.put("id", m.getId());
			map.put("newPwd", bcrypt.encode(newPwd));
			int result = mService.updatePassword(map);
		if(result>0) {
			model.addAttribute("loginUser", mService.login(m));
			return"redirect:home.do";
		}else {
			throw new MemberException("비밀번호 수정 실패.");	
			}
		}else {
			throw new MemberException("비밀번호 수정 실패.");
		}
	}

	@GetMapping("deleteMember.me")
	public String deleteMember(Model model) {
		String id = ((Member)model.getAttribute("loginUser")).getId();
		int result = mService.deleteMember(id);
			if(result>0) {
				return "redirect:logout.me"; //로그
			}else {
				throw new MemberException("회원 탈퇴 실패");
			}
	}



}



	
	

