package com.kh.spring.board.controller;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonIOException;
import com.kh.spring.board.model.exception.BoardException;
import com.kh.spring.board.model.service.BoardService;
import com.kh.spring.board.model.vo.Attachment;
import com.kh.spring.board.model.vo.Board;
import com.kh.spring.board.model.vo.PageInfo;
import com.kh.spring.board.model.vo.Reply;
import com.kh.spring.common.Pagination;
import com.kh.spring.member.model.vo.Member;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Controller
public class BoardController {
	
	@Autowired
	private BoardService bService;
	
	
	@GetMapping("list.bo")
	public String selectBoardList(@RequestParam(value="page", defaultValue="1") int currentPage, Model model,
									HttpServletRequest request) {
			
			int listCount = bService.getListCount(1);
				
			PageInfo pi = Pagination.getPageInfo(currentPage, listCount, 5);
			ArrayList<Board> list = bService.selectBoardList(pi,1);
			
			if(list != null) {
				model.addAttribute("list",list);
				model.addAttribute("pi",pi);
				model.addAttribute("loc", request.getRequestURI());
				
				return "boardList";
			} else {
				throw new BoardException("게시글 조회를 실패하였습니다.");
			}
		}
	
	@GetMapping("writeBoard.bo")
	public String writeBoard() {
		return "writeBoard";
	}
	
	@PostMapping("insertBoard.bo")
	public String insertBoard(@ModelAttribute Board b, HttpSession session) {
		String boardWriter = ((Member)session.getAttribute("loginUser")).getId();
		b.setBoardWriter(boardWriter);
		b.setBoardType(1);
		
		int result = bService.insertBoard(b);
		
		if(result > 0) {
			return "redirect:list.bo";
		} else {
			throw new BoardException("게시글 작성을 실패하였습니다.");
		}
	}
	
	@GetMapping("selectBoard.bo")
	public String selectBoard(@RequestParam("bId") int bId, @RequestParam("page") int page, HttpSession session, Model model) {
		Member loginUser = (Member)session.getAttribute("loginUser");
		String id = null;
		if(loginUser != null) {
			id = loginUser.getId();
		}
		Board board = bService.selectBoard(bId,id);
		ArrayList<Reply> list = bService.selectReply(bId);
		if(board != null) {
			model.addAttribute("b",board);
			model.addAttribute("page",page);
			model.addAttribute("list", list);
			return "boardDetail";
		}else {
			throw new BoardException("게시글 상세보기를 실패하였습니다.");
			
		}
	}
	
	@GetMapping(value="insertReply.bo", produces="application/json; charset=UTF-8")
	@ResponseBody
	public String  insertReply(@ModelAttribute Reply r) {
		int result = bService.insertReply(r);
		ArrayList<Reply> list = bService.selectReply(r.getRefBoardId());
		
		JSONArray array = new JSONArray();
		for(Reply reply : list) {
			JSONObject json = new JSONObject(); //키와 밸류의 쌍으로 {key : value}
			json.put("reply", reply.getReplyId());
			json.put("replyContent", reply.getReplyContent());
			json.put("refBoardId", reply.getRefBoardId());
			json.put("replyWriter", reply.getReplyWriter());
			json.put("nameNick", reply.getNickName());
			json.put("replyCreateDate", reply.getReplyCreateDate());
			json.put("replyModifyDate", reply.getReplyModifyDate());
			json.put("replyStatus", reply.getReplyStatus());
			
			array.put(json);
		}
		return array.toString();
	}
	
	@GetMapping("deleteReply.bo")
	@ResponseBody
	public String deleteReply(@RequestParam("rId") int rId) {
		int result = bService.deleteReply(rId);
		return result == 1 ? "success" : "fail";
		
	}
	
	@GetMapping("updateReply.bo")
	@ResponseBody
	public String deleteReply(@ModelAttribute Reply r) {
		int result = bService.updateReply(r);
		return result == 1 ? "success" : "fail";
	}
	
	@PostMapping("updateForm.bo")
	public String updateForm(@RequestParam("boardId") int bId, @RequestParam("page") int page, Model model) {
		Board b = bService.selectBoard(bId, null);
		model.addAttribute("b", b);
		model.addAttribute("page", page);
		return "board/edit";
		
	}
	
	@PostMapping("updateBoard.bo")
	public String updateBoard(@ModelAttribute Board b, @RequestParam("page") int page, Model model,
			                  RedirectAttributes ra) {
		b.setBoardType(1);
		int result = bService.updateBoard(b);
		if(result > 0) {
//			model.addAttribute("bId", b.getBoardId());
//			model.addAttribute("page", page);
//			return "redirect:selectBoard.bo?bId="+ b.getBoardId() + "&page=" + page;
			
			ra.addAttribute("bId", b.getBoardId());
			ra.addAttribute("page", page);
			return "redirect:selectBoard.bo";
		}else {
			throw new BoardException("게시글 수정 실패");
		}
	}
	@PostMapping("delete.bo")
	public String deleteBoard(@RequestParam("boardId")  int bId, RedirectAttributes ra) {
		int result = bService.deleteBoard(bId);
		if(result > 0) {
			ra.addAttribute("bId", bId);
			return "redirect:list.bo";
		}else {
			throw new BoardException("게시글 삭제 실패");
		}
	}
	
	@GetMapping("list.at")
	public String selectAttmList(@RequestParam(value="page", defaultValue="1") int currentPage, Model model, HttpServletRequest request) {
		int listCount = bService.getListCount(2);
		PageInfo pi = Pagination.getPageInfo(currentPage, listCount, 9);
		ArrayList<Board> bList = bService.selectBoardList(pi, 2);
		ArrayList<Attachment> aList = bService.selectAttmBoardList(null);
		if(bList != null) {
			model.addAttribute("pi", pi);
			model.addAttribute("bList", bList);
			model.addAttribute("aList", aList);
			model.addAttribute("loc", request.getRequestURI());
			return "attmList";
		}else {
			throw new BoardException("첨부파일 게시글 조회 실패");
		}
	}
	
	@GetMapping("writeAttm.at")
	public String moveToWriteAttm() {
		return "writeAttm";
	}

	@PostMapping("insertAttm.at") //StandardServletMultipartResolver가 내장되어있어, 라이브러리를 받지 않아도 됨
	public String insertAttm(@ModelAttribute Board b, @RequestParam("file") ArrayList<MultipartFile> files, HttpServletRequest request) {
		String id = ((Member)request.getSession().getAttribute("loginUser")).getId();
		b.setBoardWriter(id);
		ArrayList<Attachment> list = new ArrayList<Attachment>();
		
		for(int i = 0; i < files.size(); i++) {
			MultipartFile upload = files.get(i);//여기서 i는 ArrayList에서 가져옴
			//if(!upload.getOriginalFilename().equals("")) {
			if(upload != null &&!upload.isEmpty()) {//여기서 isEmpty는 size를 의미. 그래서 size가 0인것(즉, 빈 파일)은 안 넘어옴
				String[] returnArr = saveFile(upload);
				
				Attachment a = new Attachment();
				a.setOriginalName(upload.getOriginalFilename());
				a.setRenameName(returnArr[1]);
				a.setAttmPath(returnArr[0]);
				
				list.add(a);
			}
			
		}
		
		for(int i = 0; i < list.size(); i++) {
			Attachment a = list.get(i);
			if(i == 0) {
				a.setAttmLevel(0);
			}else {
				a.setAttmLevel(1);
			}
		}
		
		int result1 = 0;
		int result2 = 0;
		if(list.isEmpty()) {
			b.setBoardType(1);
			result1 = bService.insertBoard(b);
		}else {
			b.setBoardType(2);
			result1 = bService.insertBoard(b);
			for(Attachment a : list) {
				a.setRefBoardId(b.getBoardId());
			}
			result2 = bService.insertAttm(list);
		}
		
		if(result1 + result2 == list.size() + 1) {
			if(result2 == 0) {
				return "redirect:list.bo";
			}else {
				return "redirect:list.at";
			}
			
		}else {
			for(Attachment a : list) {
				deleteFile(a.getRenameName());
			}
			throw new BoardException("첨부파일 게시글 작성을 실패했습니다");
		}
		
	}
	public String[] saveFile(MultipartFile upload) {
		String savePath = "C:\\uploadFiles";
		
		File folder = new File(savePath);
		if(!folder.exists()) {
			folder.mkdirs();
		}
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssSSS");
		int ranNum = (int)(Math.random()*1000000);
		String originFileName = upload.getOriginalFilename();
		String renameFileName = sdf.format(new Date()) + ranNum + originFileName.substring(originFileName.lastIndexOf("."));
		
		String renamePath = folder + "\\" + renameFileName;
		try {
			upload.transferTo(new File(renamePath));
		} catch (Exception e) {
			System.out.println("파일 전송 에러 : "+ e.getMessage());
			e.printStackTrace();
		} 
		String[] returnArr = new String[2];
		returnArr[0] = savePath;
		returnArr[1] = renameFileName;
		
		return returnArr;
	}
	
	public void deleteFile(String fileName) {
		String savePath = "C:\\uploadFiles";
		File f = new File(savePath + "\\" + fileName);
		if(f.exists()) {
			f.delete();
		}
	}
	
	@GetMapping("selectAttm.at")
	public String selectAttm(@RequestParam("bId") int bId, @RequestParam("page") int page, HttpSession session,
			Model model) {
		Member loginUser = (Member) session.getAttribute("loginUser");
		String id = null;
		if (loginUser != null) {
			id = loginUser.getId();
		}
		Board b = bService.selectBoard(bId, id);
		ArrayList<Attachment> list = bService.selectAttmBoardList((Integer) bId);

		if (b != null) {
			model.addAttribute("b", b);
			model.addAttribute("list", list);
			model.addAttribute("page", page);
			return "attmDetail";
		} else {
			throw new BoardException("첨부파일 게시글 상세보기를 실패했습니다");
		}

	}
	
	@PostMapping("updateForm.at")
	public String updateAttmForm(@RequestParam("boardId") int bId, @RequestParam("page") int page, Model model) {
		Board b = bService.selectBoard(bId, null);
		ArrayList<Attachment> list = bService.selectAttmBoardList((Integer)bId);
		
		model.addAttribute("b", b);
		model.addAttribute("list", list);
		model.addAttribute("page", page);
		return "attm/edit";
	}
	
	@PostMapping("updateAttm.at")
	public String updateAttm(@ModelAttribute Board b, @RequestParam("page") int page, 
			                 @RequestParam("deleteAttm") ArrayList<String> deleteAttm, 
			                 @RequestParam("file") ArrayList<MultipartFile> files, 
			                 HttpServletRequest request, Model model, RedirectAttributes ra) {
		
		/*
		 1. 새 파일이 있는 경우
		  	(1) 기존 파일 모두 삭제 -> insert + delete(all)
		  		-새 파일 중에서 level 0, 1 지정
		  	(2) 기존 파일 일부 삭제 -> insert + delete
		  		-삭제할 파일의 level 검사 후, 해당 파일의 레벨이 0이면 기존 파일의 레벨을 0으로 수정
		  	(3) 기존 파일 모두 유지 -> insert
		 2. 새 파일이 없는 경우 
		 	(1) 기존 파일 모두 삭제 -> delete(all)
		 		-일반 게시판으로 이동
		  	(2) 기존 파일 일부 삭제 -> delete
		  		-삭제할 파일의 level 검사 후, 해당 파일의 레벨이 0이면 기존 파일의 레벨을 0으로 수정
		  	(3) 기존 파일 모두 유지 -> board만 수정
		 */
		
		b.setBoardType(2);
		
		ArrayList<Attachment> list = new ArrayList<>();
		for(int i = 0; i < files.size(); i++) {
			MultipartFile upload = files.get(i);
			if(upload != null && !upload.isEmpty()) {
				String[] returnArr = saveFile(upload);
				Attachment a = new Attachment();
				a.setOriginalName(upload.getOriginalFilename());
				a.setRenameName(returnArr[1]);
				a.setAttmPath(returnArr[0]);
				list.add(a);
			}
		}
		
		ArrayList<String> delRename = new ArrayList<String>();
		ArrayList<Integer> delLevel = new ArrayList<Integer>();
		for(String rename : deleteAttm) {
			if(!rename.equals("none")) {
				String[] split = rename.split("/");
				delRename.add(split[0]);
				delLevel.add(Integer.parseInt(split[1]));
			}
		}
		int deleteAttmResult = 0;
		boolean existBeforeAttm = true;
		if(!delRename.isEmpty()){
			deleteAttmResult = bService.deleteAttm(delRename);
			if(deleteAttmResult > 0) {
				for(String rename : delRename) {
					deleteFile(rename);
				}
			}
		}
		
		if(delRename.size() == deleteAttm.size()) {
			existBeforeAttm = false;
			if(list.isEmpty()) {
				b.setBoardType(1);
			}
		}else {
			for(int level : delLevel) {
				if(level == 0) {
					bService.updateAttmLevel(b.getBoardId());
					break;
				}
			}
		}
		
		for(int i = 0; i<list.size(); i++) {
			Attachment a = list.get(i);
			a.setRefBoardId(b.getBoardId());
			
			if(existBeforeAttm) {
				a.setAttmLevel(1);
			}else {
				if(i == 0) {
					a.setAttmLevel(0);
				}else {
					a.setAttmLevel(1);
				}
			}
		}
		
		int updateBoardResult = bService.updateBoard(b);
		int updateAttmResult = 0;
		if(!list.isEmpty()) {
			updateAttmResult = bService.insertAttm(list);
		}
		
		if(updateBoardResult + updateAttmResult == list.size() + 1) {
			if(delRename.size() == deleteAttm.size() && updateAttmResult == 0) {
				return "redirect:list.bo";
			}else {
//				model.addAttribute("bId", b.getBoardId());
//				model.addAttribute("page", page);
				ra.addAttribute("bId", b.getBoardId());
				ra.addAttribute("page",page);
				return "redirect:selectAttm.at";
			}
		}else {
			throw new BoardException("첨부파일 게시글 수정 실패");
		}
		
	}
	
	@PostMapping("delete.at")
	public String deleteAttmBoard(@RequestParam("boardId") int bId) {
		int result1 = bService.deleteBoard(bId);
		int result2 = bService.statusNAttm(bId);
		
		if(result1 > 0 && result2 > 0) {
			return "redirect:list.at";
		}else {
			throw new BoardException("게시글 삭제 실패");
		}
	}
	
	@GetMapping(value="topList.bo")
	@ResponseBody
	public void topList(HttpServletResponse response) {
		ArrayList<Board> list = bService.topList();
		
		GsonBuilder gb = new GsonBuilder().setDateFormat("yyyy-MM-dd");
		Gson gson = gb.create();
		response.setContentType("application/json; charset=UTF-8");
		try {
			gson.toJson(list, response.getWriter());
		} catch (JsonIOException e) {
			
			e.printStackTrace();
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		
		
	}
}
