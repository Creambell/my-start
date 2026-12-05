package com.kh.spring.member.controller;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.ModelAndView;

import com.kh.spring.member.model.execption.MemberException;
import com.kh.spring.member.model.service.MemberService;
import com.kh.spring.member.model.vo.Member;

			// @Componet -> 단순한 빈(객체)만 생성해줍니다. @컨트롤러의 부모 
@Controller // 스프링은 객체를 만들어주는데 컨트롤러를 만들수 있는 어노테이션을 불러와 객체를 생성했습니다.
@SessionAttributes("loginUser") // loginUser라는 키가 모델에 생기면 세션에 올립니다.
public class MemberController {
	
	@Autowired
	private BCryptPasswordEncoder bcrypt;
	
	// 클래스의 이름이 바뀌어도 괜찮게 인터페이스를 끼워놓습니다.
	
	//private MemberService mService = new MemberService(); // 반복될때마다 실행이 안되게 필드로 옮겼습니다.이를 결합도 줄이기라고 합니다.
	@Autowired // 만든 객체를 활용할 수 있게 만드는 di의존성 주입
	private MemberService mService;
	
	private Logger logger = LoggerFactory.getLogger(MemberController.class);//로그 정보를 받아줄 컨트롤러 소가로안으로
	//enroll에 작성중 현재 debug안에 메세지 적어줌 이거 해주고 log4j에 등록해주러 출발
	
	
	@RequestMapping("loginView.me") // @(어노테이션)들은 안에 내용이 한개면 자동으로 value=가 됩니다.
	public String moveToLoginView() { // Dispatcher가 주소 찾을때 이 친구로 찾습니다.
//		System.out.println(bcrypt.encode("pass01")); 비밀번화 암호화 받아서
//		System.out.println(bcrypt.encode("pass02")); 오라클데이터의 비번에 바꿔넣기
		return "login";
	}
	
	/**파라미터를 전송받는 방법 */ 
	// 1. HttpSErvletRequest를 이용하기
//	@RequestMapping("login.me")
//	public void login(HttpServletRequest request) {
//		String id = request.getParameter("id");
[REDACTED: local credential or account setting]
//		
//		System.out.println("id1 : "+ id);
//		System.out.println("pw1 : "+ pwd);
//	}
	
//	// 2. @RequestParam 이용하기
//	@RequestMapping("login.me")
//	public void login(@RequestParam(value="id", defaultValue="hello") String id,
//					  @RequestParam(value="pwd", defaultValue="world") String pwd,
//					  @RequestParam(value="test", required=false) String test) {
//		
//		
//	System.out.println("id2:"+id);
//	System.out.println("pw2:"+pwd);
//	System.out.println("test:"+test);
//	}
	
//	// 3. RequestParam 생략하기 디폴트나 리콰이어를 못넣음, 변수 명을 신경써줘야함, 가독성떨어짐
//	@RequestMapping("login.me") 변수명과 파라미터명이 같아야합니다.
//	public void login(String id, String pwd) {
//		System.out.println("id3:"+id);
//		System.out.println("pw3:"+pwd);
//	}
	
//	 4. @ModelAttribute 이용하기
//	@RequestMapping("login.me")클래스 안에 기본생성자와 setter가 구현되어있어야합니다.
//	public void login(@ModelAttribute Member m) {
//		
//		System.out.println("id4:"+ m.getId());
//		System.out.println("pw4:"+ m.getPwd());
//	}
		
//	// 5. @ModelAttribute 생략하기
//	@RequestMapping("login.me")
//	public void login(Member m) {
//		Member loginUser = mService.login(m);
//		System.out.println(loginUser);
//	}
	
	/** 데이터를 전달하는 방법 */
	// 1. Model 이용하기
//	@RequestMapping("login.me")
//	public String login(Member m, Model model, HttpSession session) {
//		Member loginUser = mService.login(m);
//		if(loginUser != null) {
//			session.setAttribute("loginUser", loginUser);
//			return "redirect:home.do"; // sendRedirect
//		} else {
//			model.addAttribute("msg","로그인에 실패하였습니다."); // request.setAttribute("msg","~~");
//			return "../common/errorPage"; // forward
//		}
//	}
		
	// 2. ModelAndView 이용하기
//	@RequestMapping("login.me")
//	public ModelAndView login(Member m, ModelAndView mv, HttpSession session) {
//		Member loginUser = mService.login(m);
//		if(loginUser != null) {
//			session.setAttribute("loginUser", loginUser);
//			mv.setViewName("redirect:home.do");
//		} else {
//			mv.addObject("msg","로그인에 실패했습니다.");
//			mv.setViewName("../common/errorPage");
//			
//		}
//		return mv;
//	}	
	// HttpSession 무효화	
//	@RequestMapping("logout.me")
//	public String logout(HttpSession session) {
//		session.invalidate();
//		return "redirect:home.do";
//	}
	
	// 3. session에 저장할 때 @SessionAttribute 이용하기
	// Model Attribute가 추가될 때 자동으로 키 값을 찾아 세션에 등록
//	@RequestMapping("login.me")
//	public ModelAndView login(Member m, ModelAndView mv) {
//		Member loginUser = mService.login(m);
//		if(loginUser != null) {
//			mv.addObject("loginUser",loginUser);
//			mv.setViewName("redirect:home.do");
//		} else {
////			mv.addObject("msg","로그인에 실패했습니다.");
////			mv.setViewName("../common/errorPage");
//			throw new MemberException("로그인을 실패했습니다.");
//		}
//		
//		return mv;
//	}
	
	// @SessionAttribute 무효화	
	@RequestMapping("logout.me")
	public String logout(SessionStatus status) {
		status.setComplete();
		return "redirect:home.do";
	}	
	
	@RequestMapping("enroll.me")
	public String enroll() {
		logger.debug("회원등록페이지");
		return "enroll";
	}
	
	@RequestMapping("insertMember.me")
	public String insertMember(@ModelAttribute Member m, @RequestParam("emailId") String emailId, @RequestParam("emailDomain") String emailDomain) {
		
		String email = null;
		if(!emailId.equals("")) {
			email = emailId + "@" + emailDomain;
		}
		m.setEmail(email);
		
		m.setPwd(bcrypt.encode(m.getPwd()));
		
		int result = mService.insertMember(m);
		if(result > 0) {
			return "redirect:home.do";
		}else {
			throw new MemberException("회원가입을 실패하였습니다.");
		}
		
	}
	
	// 암호화 로그인
	@RequestMapping("login.me")
	public ModelAndView login(Member m, ModelAndView mv, @RequestParam("beforeURL")String beforeURL) {
		Member loginUser = mService.login(m);
		if(bcrypt.matches(m.getPwd(), loginUser.getPwd())) {
			//logger.info(m.getId()); // logger추가
			mv.addObject("loginUser",loginUser);
			
			// 07-03 login.jsp스크립트에 따른 if 추가/변경
			if(beforeURL.equals("")) {
				mv.setViewName("redirect:home.do");
			} else {
				mv.setViewName("redirect:" + beforeURL);
			}
		} else {
			throw new MemberException("로그인을 실패했습니다.");
		}
		
		return mv;
	}
	
	@RequestMapping("myInfo.me")
	public String myInfo(Model model, HttpSession session) {
		String id = ((Member)session.getAttribute("loginUser")).getId();
		ArrayList<HashMap<String,Object>> list = mService.selectMyList(id);
		model.addAttribute("list",list);
		return "myInfo";
	}
	
	@RequestMapping("editMyInfo.me")
	public String editMyInfo() {
		return "edit";
	}
	
	@RequestMapping("updateMember.me")
	public String updateMember(@ModelAttribute Member m,
								@RequestParam("emailId") String emailId,@RequestParam("emailDomain") String emailDomain, Model model) {
		String email = null;
		if(!emailId.trim().equals("")) {
			email = emailId + "@" + emailDomain;
		}
		m.setEmail(email);
		
		int result = mService.updateMember(m);
		if(result > 0) {
			model.addAttribute("loginUser",mService.login(m));
			return "redirect:myInfo.me";
		} else {
			throw new MemberException("회원수정을 실패하였습니다.");
		}
	}
	@RequestMapping("updatePassword.me")
	public String updatePassword(Model model,@RequestParam("currentPwd") String currentPwd, @RequestParam("newPwd") String newPwd) {
		Member m = (Member)model.getAttribute("loginUser");
		if(bcrypt.matches(currentPwd, m.getPwd())) {
			HashMap<String, String> map = new HashMap<String,String>();
			map.put("id", m.getId());
			map.put("newPwd", bcrypt.encode(newPwd));
			
			int result = mService.updatePassword(map);
			if(result>0) {
				model.addAttribute("loginUser",mService.login(m));
				return "redirect:home.do";
			} else {
				throw new MemberException("비밀번호 수정을 실패하였습니다.");
			}
		} else {
			throw new MemberException("비밀번호 수정을 실패하였습니다.");
		}
		
	}
	@RequestMapping("deleteMember.me")
	public String deleteMember(Model model) {
		String id = ((Member)model.getAttribute("loginUser")).getId();
		int result = mService.deleteMember(id);
		
		if(result > 0 ) {
			return "redirect:logout.me";
		} else {
			throw new MemberException("탈퇴 중 오류가 발생하였습니다.");
		}
	}
	
	@RequestMapping("checkId.me")
	public void checkId(@RequestParam("id") String id ,PrintWriter out) {
		int count = mService.checkId(id);
		String result = count == 0 ? "yes" : "no";
		out.print(result);
		// return result; // aJax로 넘어갈테니 반환을 굳이 경로로 하지 않아도 된다.
	}
	
	@RequestMapping("checknickName.me")
	@ResponseBody
	public String checknickName(@RequestParam("nickName") String nickName) {
		int count = mService.checknickName(nickName);
//return count == 0 ? "yes" : "no"; // 이상태이면 viewResolver가 경로를 만들기 때문에 데이터 상태로 보낼려면
		return count == 0 ? "yes" : "no";  // @ResponseBody 를 써주면 데이터상태로 보낼 수 있습니다.
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
}
