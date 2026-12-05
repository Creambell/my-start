package com.kh.spring.board.controller;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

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

@Controller
public class BoardController {
	@Autowired
	private BoardService bService;
	
	@RequestMapping("list.bo")
	public String selectBoardList(@RequestParam(value="page", defaultValue="1") int currentPage, Model model) {
		
		int listCount = bService.getListCount(1);
			
		PageInfo pi = Pagination.getPageInfo(currentPage, listCount, 5);
		ArrayList<Board> list = bService.selectBoardList(pi,1);
		
		if(list != null) {
			model.addAttribute("list",list);
			model.addAttribute("pi",pi);
			
			return "boardList";
		} else {
			throw new BoardException("게시글 조회를 실패하였습니다.");
		}
	}
	
	@RequestMapping("writeBoard.bo")
	public String writeBoard() {
		return "writeBoard";
	}
	
	@RequestMapping("insertBoard.bo")
	public String insertBoard(@ModelAttribute Board b, HttpSession session) {
		String boardWriter = ((Member)session.getAttribute("loginUser")).getId();
		b.setBoardWriter(boardWriter);
		b.setBoardType(1);
		
//		System.out.println("insert 전 b : ");
//		System.out.println(b);
		int result = bService.insertBoard(b);
//		System.out.println(b); 콘솔을 보면 보드아이디로 구분이 가능하게 되었다.
		
		if(result > 0) {
			return "redirect:list.bo";
		} else {
			throw new BoardException("게시글 작성을 실패하였습니다.");
		}
		
	}
	
	
	
	
	@RequestMapping("selectBoard.bo")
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
			model.addAttribute("list",list);
			return "boardDetail";
		}else {
			throw new BoardException("게시글 상세보기를 실패하였습니다.");
			
		}
	}
	
	@RequestMapping("updateForm.bo")
	public String updateForm(@RequestParam("boardId") int bId,@RequestParam("page") int page,Model model) {
		Board b = bService.selectBoard(bId, null);
		model.addAttribute("b",b);
		model.addAttribute("page",page);
		return "edit";
	}
	
	@RequestMapping("updateBoard.bo")
	public String updateBoard(@ModelAttribute Board b,@RequestParam("page") int page, Model model) {
		int result = bService.updateBoard(b);
		b.setBoardType(1);
		if(result > 0) {
			model.addAttribute("bId",b.getBoardId()); // 리다이렉트해야하면 그냥 모델로 쿼리스트링을 보내줍니다.
			model.addAttribute("page",page);
			return "redirect:selectBoard.bo";
		}else {
			throw new BoardException("게시글 수정을 실패했습니다.");
		}
	}
	
	@RequestMapping("delete.bo")
	public String deleteBoard(@RequestParam("boardId") int bId) {
		int result = bService.deleteBoard(bId);
		if(result > 0) {
			return "redirect:list.bo";
		}else {
			throw new BoardException("게시글 삭제을 실패했습니다.");
		}
	}
	
	@RequestMapping("list.at")//page를 띄우면서 별다른 요청이없으면 1이 나오게 표시 required는 있을수도, 없을수도 있다는 required=true;
	public String selectAttmList(@RequestParam(value = "page", defaultValue="1") int currentPage
								,Model model) {
		int listCount = bService.getListCount(2);
		PageInfo pi = Pagination.getPageInfo(currentPage, listCount, 9);
		
		ArrayList<Board> bList = bService.selectBoardList(pi, 2);
		ArrayList<Attachment> aList = bService.selectAttmBoardList(null);
		
		if(bList != null) {
			model.addAttribute("pi",pi);
			model.addAttribute("bList",bList);
			model.addAttribute("aList",aList);
			return "attmList";
		}else {
			throw new BoardException("첨부파일 게시글 조회를 실패하였습니다.");
		}
	}
	
	@RequestMapping("writeAttm.at")
	public String writeAttm() {
		return "writeAttm";
	}
	
	@RequestMapping("insertAttm.at") // 파일 추가할수있는 경로
	public String insertAttm(@ModelAttribute Board b,@RequestParam("file") ArrayList<MultipartFile> files
							,HttpServletRequest request) {
		String id = ((Member)request.getSession().getAttribute("loginUser")).getId();
		b.setBoardWriter(id);
		
		ArrayList<Attachment> list = new ArrayList<Attachment>(); // 멀티파일을 받아온애들을 att로 바꿔서 넣음
		for(int i=0; i< files.size(); i++) {
			MultipartFile upload = files.get(i);
			
			//if(!upload.getOriginalFilename().equals("")) { 파일이없으면 뜨지않습니다.+내용이 비어져있어도 가져옵니다.
			if(upload !=null && !upload.isEmpty()) { //이건 정확히는 size가 없으면 발동합니다.
				String[] returnArr = saveFile(upload,request);
				
				Attachment a = new Attachment();
				a.setOriginalName(upload.getOriginalFilename());
				a.setRenameName(returnArr[1]);
				a.setAttmPath(returnArr[0]);
				
				list.add(a);
				//System.out.println(list); 찍힘
			}
			
		}
		for(int i =0; i < list.size(); i++) {
			Attachment a = list.get(i);
			if(i == 0) {
				a.setAttmLevel(0);
			} else {
				a.setAttmLevel(1);
			}
		}
		
		int result1 = 0;
		int result2 = 0;
		if(list.isEmpty()) {
			b.setBoardType(1);
			result1 = bService.insertBoard(b);
		} else {
			b.setBoardType(2);
			result1 = bService.insertBoard(b);
			for(Attachment a : list) {
				a.setRefBoardId(b.getBoardId());
			}
			result2 = bService.insertAttm(list);
		}
		
		if(result1 + result2 == 1 + list.size()) {
			if(result2 == 0) {
				return "redirect:list.bo";
			} else {
				return "redirect:list.at";
			}
		} else {
			for(Attachment a : list) {
				deleteFile(a.getRenameName(), request);
			}
			throw new BoardException("첨부파일 게시글 작성을 실패했습니다.");
		}
		

	}
	
	public String[] saveFile(MultipartFile upload, HttpServletRequest request) {
		String savePath = request.getSession().getServletContext().getRealPath("resources") + "\\uploadFiles";
		
		File folder = new File(savePath); // 파일 만들기 io
		if(!folder.exists()) {
			folder.mkdirs();
		}
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssSSS");
		int ranNum = (int)(Math.random()*100000);
		String originFileName = upload.getOriginalFilename();
		String renameFileName = sdf.format(new Date()) + ranNum + originFileName.substring(originFileName.lastIndexOf("."));
		
		String renamePath = folder + "\\" + renameFileName;
		try {
			upload.transferTo(new File(renamePath));
		} catch (Exception e) {
			System.out.println("파일 전송 에러 : " + e.getMessage());
		}
		
		String[] returnArr = new String[2];
		returnArr[0] = savePath;
		returnArr[1] = renameFileName;
		
		return returnArr;
	}
	
	public void deleteFile(String fileName, HttpServletRequest request) { // 들어온 이미지 지우기
		String savePath = request.getSession().getServletContext().getRealPath("resources") + "\\uploadFile";
		File f = new File(savePath + "\\" + fileName);
		if(f.exists()) {
			f.delete();
		}
	}
	
	@RequestMapping("selectAttm.at")
	public String selectAttm(@RequestParam("bId") int bId, HttpSession session,@RequestParam("page") int page,Model model) {
		Member loginUser = (Member)session.getAttribute("loginUser");
		String id = null;
		if(loginUser != null) {
			id = loginUser.getId();
		}
		Board b = bService.selectBoard(bId, id);
		ArrayList<Attachment> list = bService.selectAttmBoardList((Integer)bId);
		
		if(b != null) {
			model.addAttribute("b",b);
			model.addAttribute("list",list);
			model.addAttribute("page",page);
			return "attmDetail";
		} else {
			throw new BoardException("첨부파일 게시글 상세보기를 실패하였습니다.");
		}
	}
	
	@RequestMapping("updateForm.at")
	public String updateAttmForm(@RequestParam("boardId") int bId,@RequestParam("page") int page,Model model) {
		Board b = bService.selectBoard(bId, null);
		ArrayList<Attachment> list = bService.selectAttmBoardList((Integer)bId);
		
		model.addAttribute("b",b);
		model.addAttribute("list",list);
		model.addAttribute("page",page);
		
		return "edit";
	}
	
	@RequestMapping("updateAttm.at")
	public String updateAttm(@ModelAttribute Board b,@RequestParam("page") int page,@RequestParam("deleteAttm") ArrayList<String> deleteAttm,
								@RequestParam("file") ArrayList<MultipartFile> files,HttpServletRequest request, Model model) {
		/*
		 *  1. 새파일 o
		 * 		(1) 기존 파일 모두 삭제 --> insert + delete(all)
		 * 				새 파일 중에서 level 0, 1 지정
		 * 		(2) 기존 파일 일부 삭제 --> insert + delete 
		 * 				삭제할 파일의 level 검사 후 , 해당 파일의 레벨이 0이면 기존 파일의 레벨을 0으로 수정
		 * 		(3) 기존 파일 모두 유지 --> insert
		 *  2. 새파일 x 
		 *  	(1) 기존 파일 모두 삭제 --> delete(all)
		 *  			일반 게시판으로 이동
		 * 		(2) 기존 파일 일부 삭제 --> delete 
		 * 				삭제할 파일의 level 검사 후 , 해당 파일의 레벨이 0이면 기존 파일의 레벨을 0으로 수정
		 * 		(3) 기존 파일 모두 유지 --> board만 수정
		 */
		
		b.setBoardType(2);
		
		ArrayList<Attachment> list = new ArrayList<>();
		for(int i =0; i< files.size(); i++) {
			MultipartFile upload = files.get(i);
			if(upload != null && !upload.isEmpty()) {
				String[] returnArr = saveFile(upload, request);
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
		if(!delRename.isEmpty()) {
			deleteAttmResult = bService.deleteAttm(delRename);
			if(deleteAttmResult > 0) {
				for(String rename : delRename) {
					deleteFile(rename,request);
				}
			}
			
			// attm.size는 view에 있는걸 다 가져옴
			// view의 갯수와 비어있지않고 가져온갯수와 숫자가 맞으면 전부 삭제합니다.
			// delRename은 첨부파일의 개수를 deleteAttm은 모든 파일의 개수를 셉니다.
			if(delRename.size() == deleteAttm.size()) { 
				existBeforeAttm = false;
				if(list.isEmpty()) {
					b.setBoardType(1);
				}
			} else {
				for(int level : delLevel) {
					if(level == 0) {
						bService.updateAttmLevel(b.getBoardId());
						break;
					}
				}
			}
		}
		
		for(int i =0; i < list.size(); i++) {
			Attachment a = list.get(i);
			a.setRefBoardId(b.getBoardId());
			
			if(existBeforeAttm) {
				a.setAttmLevel(1);
			} else {
				if( i ==0 ) {
					a.setAttmLevel(0);
				} else {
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
			} else {
				model.addAttribute("bId",b.getBoardId());
				model.addAttribute("page",page);
				return "redirect:selectAttm.at";
			} 
			} else {
				throw new BoardException("첨부파일 게시글수정을 실패하였습니다.");
		}
		
		}
	
	@RequestMapping("delete.at")
	public String deleteAttm(@RequestParam("boardId") int bId) {
		int result1 = bService.deleteBoard(bId);
		int result2 = bService.statusNAttm(bId);
		
		if(result1 >0 && result2 >0) {
			return "redirect:list.at";
		} else {
			throw new BoardException("첨부파일 게시글 삭제를 실패했습니다.");
		}
		
	}
	// 댓글 쓰기
	@RequestMapping(value ="insertReply.bo", produces="application/json; charset=UTF-8") // json받는 방식과 인코딩 문제
	@ResponseBody
	public String insertReply(@ModelAttribute Reply r) {
		bService.insertReply(r);
		ArrayList<Reply> list = bService.selectReply(r.getRefBoardId());
		System.out.println(list);
		
		JSONArray array = new JSONArray(); // json을 쓸수 있게 해줍니다.
		for(Reply reply : list) {
			JSONObject json = new JSONObject(); // {key:value}
			json.put("replyId", reply.getReplyId());
			json.put("replyContent", reply.getReplyContent());
			json.put("refBoardId", reply.getRefBoardId());
			json.put("replyWriter", reply.getReplyWriter());
			json.put("nameNick", reply.getNickName()); // 원래nickName이지만 Reply가 아니라 put을 따라갑니다 보드디테일129행 확인
			json.put("replyCreataDate", reply.getReplyCreateDate());
			json.put("replyModifyDate", reply.getReplyModifyDate());
			json.put("replyStatus", reply.getReplyStatus());
			
			array.put(json);
		}
		
		return array.toString();
	}
	
	// 댓글 삭제 기능 코드
	@RequestMapping("deleteReply.bo")
	@ResponseBody // <-- 자동으로 객체가 json이나 xml을 사용할 수 있게합니다.
	public String deleteReply(@RequestParam("rId") int rId) {
		int result = bService.deleteReply(rId);
		
		return result == 1 ? "success" : "fail";
	}
	
	// 체크 아이콘 클릭시 업데이트 기능
	@RequestMapping("updateReply.bo")
	@ResponseBody
	public String updateReply(@ModelAttribute Reply r) {
		int result = bService.updateReply(r);
		return result == 1 ? "success" : "fail" ;
	}
	
	// value ="insertReply.bo", produces="application/json; charset=UTF-8" json인코딩인데 맵핑안에 써줘야함.
	// 조회수 기준으로 상위 5개 메인화면에 보여주는 게시글들입니당
//	@RequestMapping(value="topList.bo", produces="application/json; charset=UTF-8")
//	@ResponseBody // 뷰단뿐만아니라 데이터까지 보낼려면 써야합니다. 근데 이거 쓰면 한글이 꺠져서 맵핑에 추가로 적어줘야함.
//	public String topList() {
//		ArrayList<Board> list = bService.topList();
//		// 내가 가진 /list|리스트\를 ajax로 넘길려면 json을 사용해야합니다.
//		// boardId, boardTitle, nickName, boardModifyDate, boardCount
//		// 
//		
//		JSONArray array = new JSONArray();
//		for(Board board : list) { // ArrayList라서 for로 돌리나? board말고 b했으면 b.으로 가능
//			JSONObject json = new JSONObject();
//			json.put("boardId",board.getBoardId());
//			json.put("boardTitle",board.getBoardTitle());
//			json.put("nickName",board.getNickName());
//			json.put("boardModifyDate",board.getBoardModifyDate());
//			json.put("boardCount",board.getBoardCount());
//			
//			array.put(json);
//		}
//		return array.toString(); // 스트링타입으로 반환해야해요 그래서 거의 무조건 toString
//	}
	
	// 위 코드를 gson으로 간편표현 gson에서 togson있는데 이걸로 toString을 편하게 제작할수있다.
	@RequestMapping(value="topList.bo")
	@ResponseBody // 보이는 코드외에 데이터를 보내기위해서 사용한다.
	public void topList(HttpServletResponse response) {
		ArrayList<Board> list = bService.topList();
		
		GsonBuilder gb = new GsonBuilder().setDateFormat("yyyy-mm-dd");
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
