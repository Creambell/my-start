package com.kh.spring.admin.controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Properties;
import java.util.TreeMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.kh.spring.admin.model.service.AdminService;
import com.kh.spring.board.model.exception.BoardException;
import com.kh.spring.board.model.vo.Attachment;
import com.kh.spring.board.model.vo.Board;
import com.kh.spring.board.model.vo.PageInfo;
import com.kh.spring.common.Pagination;
import com.kh.spring.member.model.vo.Member;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class AdminController {
	
	@Autowired // 의존성 주입
	private AdminService aService;
	
	//관리자URL
	@GetMapping("admin.adm")
	public String moveToAdmin(Model model) {
		
		File f = new File("D:/logs/member/");
		File[] files = f.listFiles();
		//Files안에는 읽어들어온 경로가 있음
		
		//TreeMap의 키를 String으로 정렬해서 오름차순 정렬 String = 날짜(문자열 형식) Integer = 날짜에 들어가는 로그인한 수 
		TreeMap<String, Integer> dateCount = new TreeMap<String, Integer>();
		try {
			for(File file : files) {
				BufferedReader br = new BufferedReader(new FileReader(file));
				String data;
				while((data = br.readLine()) !=null) {
					String date = data.split(" ")[0];
					if(dateCount.containsKey(date)) {
						dateCount.put(date,dateCount.get(date) + 1);
					}else {
						dateCount.put(date, 1);
					}
				}
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		ArrayList<Board> list = aService.selectBoards();
		model.addAttribute("dateData", dateCount);
		model.addAttribute("list", list);
		return "admin";
	}
	
	@GetMapping("members.adm")
	public String selectMembers(Model model) {
		ArrayList<Member> list = aService.selectMembers();
		model.addAttribute("list", list);
		return "members";
	}
	
	@GetMapping("updateInfo.adm")
	@ResponseBody // 데이터를 넘길거면 작성해야합니다.
	public String updateInfo(@RequestParam("column")String column
				,@RequestParam("id")String id,@RequestParam("data")String data) {
			// @RePa를 안써주면 부트에서는 받아들이지못함. 생략불가
			// Ensure that the compiler uses the '-parameters' flag 오류로 활성화 불가 오류가 납니다.
			// 따로 Gradle 설정을 해주면 생략해서 적을 수 있다.
		column = (column.equals("ADMIN") ? "is_admin" : (column.equals("STATUS") ? "member_status" : column));
		Properties prop = new Properties();
		prop.setProperty("column", column);
		prop.setProperty("id", id);
		prop.setProperty("data", data);
		
		int result = aService.updateInfo(prop);
		return result == 1 ? "success" : "fail" ;
	}
	
	@GetMapping("boards.adm")
	public String boards(@RequestParam(value="page", defaultValue="1") int currentPage, Model model,
            HttpServletRequest request) {
		
		int listCount = aService.getListCount(1);
		
		PageInfo pi = Pagination.getPageInfo(currentPage, listCount, 10);
		ArrayList<Board> list = aService.selectBoardList(pi,1);
		
		if(list != null) {
		model.addAttribute("list",list);
		model.addAttribute("pi",pi);
		model.addAttribute("loc",request.getRequestURI());
		
		return "boards";
		} else {
			throw new BoardException("게시글 조회 실패");
		}
		
	}
	
	@GetMapping("updateBoardStatus.adm")
	@ResponseBody
	public String updateBoardStatus(@ModelAttribute Board b,@RequestParam(value = "type",required=false)Integer type) {
		int result = aService.updateBoardStatus(b);
		// type의 1은 일반 2는 이미지게시판을 의미합니다.
		if(type != null) {
			aService.updateAttmStatus(b);
		}
		
		return result == 1 ? "success" : "fail";
		
	}
	
	@GetMapping("attms.adm")
	public String selectAttms(@RequestParam(value="page",defaultValue="1")int currentPage,Model model,
			HttpServletRequest request) {
		int listCount = aService.getListCount(2);
		PageInfo pi = Pagination.getPageInfo(currentPage,listCount,9);
		ArrayList<Board> list = aService.selectBoardList(pi,2); // null을 집어넣는 이유는 상세보기를 만들어놓고 bId를 이용해 조회하기 위해
	      
	    ArrayList<Attachment> aList = aService.selectAttmList();
	    
	    
	    
	    
	      if(list != null) {
	         model.addAttribute("pi", pi);
	         model.addAttribute("list", list);
	         model.addAttribute("loc", request.getRequestURI()); // view에서의 loc를 이용하기 위해 requestServlet을 추가해 uri가져오기 (원래는 spring에선 request가 대신 해주는데 여기선 이렇게 추가해야함)
	         model.addAttribute("aList",aList);
	         
	         
	         return "attms";
	      } else {
	         throw new BoardException("첨부파일 게시글 조회를 실패하였습니다.");
	      }
		
	}
	
	
	
}
