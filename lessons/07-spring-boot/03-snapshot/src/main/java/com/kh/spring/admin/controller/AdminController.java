package com.kh.spring.admin.controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Properties;
import java.util.TreeMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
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
import jakarta.servlet.http.HttpSession;

@Controller
public class AdminController {
	
	@Autowired
	private AdminService aService;
	
	@GetMapping("admin.adm")
	public String moveToMainAdmin(Model model, HttpSession session) {
		
		File f = new File("D:/logs/member/");
		File[] files = f.listFiles(); //파일에는 읽어들어온 로그파일의 리스트들이 들어가있음
		
		TreeMap<String, Integer> dateCount = new TreeMap<String, Integer>(); //순차적으로 찾기위해 Treemap 이용
		try { //for문에 try-catch를 한번만 하기 위해서 for문을 try-cathc를 안에 넣는다.
			for(File file : files) {
					BufferedReader br = new BufferedReader(new FileReader(file));
					String data;//readLine그자체로 받으면서 돌리면 징검다리로 데이터가 출력 1, 3, 5... 이걸 해결하기위해 변수에 담아준다
					while((data = br.readLine()) != null) {
						String date = data.split(" ")[0]; 
						if(dateCount.containsKey(date)) {
							dateCount.put(date,dateCount.get(date)+1); //키 값이 존재하면, dateCount의 date값을 불러와서 1을 더한다.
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
		
		//새로 작성한 게시글 및 사진게시글 가져오기
//		String id = ((Member)session.getAttribute("loginUser")).getId();
//		ArrayList<HashMap<String,Object>> list = aService.selectMyBoardList(id);
//		System.out.println(dateCount);
		model.addAttribute("dateData", dateCount);
//		model.addAttribute("list", list);
		return "admin";
	}
	
	@GetMapping("members.adm")
	public String moveToMembers(Model model) {
		ArrayList<Member> list = aService.selectMembers();
		model.addAttribute("list",list);
		return "members";
	}
	
	@PostMapping("updateInfo.adm")
	@ResponseBody
	public String updateInfo(@RequestParam("column") String column, @RequestParam("id") String id, @RequestParam("data") String data) {
		
		column = (column.equals("ADMIN")? "is_admin" : (column.equals("STATUS")? "member_status" : column));
		Properties prop = new Properties(); //프로퍼티스는 키와 값을 string으로 고정
		prop.setProperty("column", column);
		prop.setProperty("data", data);
		prop.setProperty("id", id);
		
		int result = aService.updateInfo(prop);
		return result == 1 ? "success" : "fail";
	}
	
	@GetMapping("boards.adm")
	public String moveToBoard(@RequestParam(value="page", defaultValue="1") int currentPage, Model model, HttpServletRequest req) {
		
		int listCount = aService.getListCount(1);
		PageInfo pi = Pagination.getPageInfo(currentPage, listCount, 10);
		ArrayList<Board> bList = aService.selectBoardList(pi, 1);
		if(bList != null) {
			model.addAttribute("bList", bList);
			model.addAttribute("pi",pi);
			model.addAttribute("loc",req.getRequestURI());
			return "boards";
		}else {
			throw new BoardException("게시글 조회에 실패");
		}
	}
	
	@GetMapping("updateBoardStatus.adm")
	@ResponseBody
	public String updateBoardStatus(@RequestParam("bId") int bId, @RequestParam("value") String value, @RequestParam(value="type", required=false) Integer type) {
		
		HashMap<Object, Object> map = new HashMap<Object, Object>();
		map.put("bId", bId);
		map.put("value", value);
		int result = aService.updateBoardStatus(map);
		
		if(type != null) {
			aService.updateAttmStatus(map);	
		}
		return result == 1 ? "success" : "fail";
	}
	
	@GetMapping("attms.adm")
	public String moveToAttms(@RequestParam(value="page", defaultValue="1") int currentPage, Model model, HttpServletRequest req) {
		
		int listCount = aService.getListCount(2);
		PageInfo pi = Pagination.getPageInfo(currentPage, listCount, 9);
		ArrayList<Board> bList = aService.selectBoardList(pi, 2);
		
		ArrayList<Attachment> aList = aService.selectAttmList();
		
		if(bList != null) {
			model.addAttribute("bList", bList);
			model.addAttribute("aList", aList);
			model.addAttribute("pi",pi);
			model.addAttribute("loc",req.getRequestURI());
			return "attms";
		}else {
			throw new BoardException("게시글 조회에 실패");
		}
	}
}
