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

   @Autowired // 의존성 주입
   private BoardService bService;
      
   @GetMapping("list.bo") // int -> Integer 로 class 화 시켜서 currentPage가 null값을 가질 수 있게 함. int -> Integer -? int?
   public String selectBoardList(@RequestParam(value="page", defaultValue="1") int currentPage, Model model,
                           HttpServletRequest request) { // 게시글에 대한 전체목록으로 넘어가려는 페이지 니까 => 데이터 필요!(게시글에 대한 전체 정보) => DB에 갖다와야 한다는 것
      // 결합도를 낮추기 위해, 객체를 필드를 빼거나(근데 빼기만 하면 객체를 직접 만들기 때문에), 객체를 framework가 처리하게 하기 위해, 인터페이스 만들기.
      
      int listCount = bService.getListCount(1);// 1이면 일반 게시판으로 간다는 것, 2면 첨부파일게시판으로 간다는것
      System.out.println(listCount);
      
      PageInfo pi = Pagination.getPageInfo(currentPage, listCount, 5);
      ArrayList<Board> list = bService.selectBoardList(pi, 1);
      
      if(list != null) {
         model.addAttribute("list", list);
         model.addAttribute("pi", pi);
         model.addAttribute("loc", request.getRequestURI()); // loc를 받기 위해 model추가
         
         return "boardList";
      } else {
         throw new BoardException("게시글 조회를 실패하였습니다.");
      }
      
   }
   
   @GetMapping("writeBoard.bo")
   public String writeBoard() {
      return "writeBoard";
   }
   
   @GetMapping("insertBoard.bo")
   public String insertBoard(@ModelAttribute Board b, HttpSession session) {
      String boardWriter = ((Member)session.getAttribute("loginUser")).getId();
      b.setBoardWriter(boardWriter);
      b.setBoardType(1);
      
//      System.out.println("insert 전의 b : ");
//      System.out.println(b);
      int result = bService.insertBoard(b);
//      System.out.println("insert 후의 b : ");
//      System.out.println(b);
      
      if(result > 0) {
         return "redirect:list.bo";
      } else {
         throw new BoardException("게시글 작성을 실패하였습니다.");
      }
      
   }
   
   @GetMapping("selectBoard.bo")
    public String selectBoard(@RequestParam("bId") int bId, @RequestParam("page") int page,
                         HttpSession session, Model model) {
      Member loginUser = (Member)session.getAttribute("loginUser");
      String id = null;
      if(loginUser != null) {
         id = loginUser.getId();
      }
        Board board = bService.selectBoard(bId, id);
        ArrayList<Reply> list = bService.selectReply(bId);
        System.out.println(board);
        if(board != null) {
           model.addAttribute("b", board);
           model.addAttribute("page", page);
           model.addAttribute("list", list);
           return "boardDetail";
        } else {
           throw new BoardException("게시글 상세보기를 실패하였습니다.");
        }
    }
   
   @PostMapping("updateForm.bo")
   public String updateForm(@RequestParam("boardId") int bId, @RequestParam("page") int page, Model model) {
      Board b = bService.selectBoard(bId, null);
      model.addAttribute("b", b);
      model.addAttribute("page", page);
      return "board/edit";
      // edit이라는 view가 views에 중복되기 때문에, 경로를 지정해주어 구분해줌(TemplateResolver에 경로 지정되어있는거)
   }
   
   @PostMapping("updateBoard.bo")                              // redirect를 request영역에 저장하기 위해 model을 추가
   public String updateBoard(@ModelAttribute Board b, @RequestParam("page") int page, RedirectAttributes ra) { 
      b.setBoardType(1);                                          // Model model대신 redirect로 전달할 값이 있을떄 쓰는 인자(boot에선 Model대신 이걸 씀)
      int result = bService.updateBoard(b);
      if(result > 0) {
//         return "redirect:selectBoard.bo?bId=" + b.getBoardId() + "&page=" + page; // selectBoard.bo가 받아오는 parmeter과 맞지 않아, 직접 추가해서 redirect를 해주어야 함. 근데 이렇게 쓰면 오타가 자주날수 있기 때문에(특히 띄어쓰기)
//         model.addAttribute("bId", b.getBoardId()); 
//         model.addAttribute("page", page);
         ra.addAttribute("bId", b.getBoardId()); 
         ra.addAttribute("page", page);
         return "redirect:selectBoard.bo"; //redirect는 sendRedirect와 똑같은 역할을 해서 ,request와 redirect가 새로 만들어지는것이기 떄문에, model은 query string으로 넣어주는것.(spring에선 데이터가 유지됨)
      } else {
         throw new BoardException("게시글 수정을 실패했습니다.");
      }
   }
   
   @PostMapping("delete.bo")
   public String deleteBoard(@RequestParam("boardId") int bId) {
      int result = bService.deleteBoard(bId);
      if(result > 0 ) {
         return "redirect:list.bo";
      } else {
         throw new BoardException("게시글 삭제를 실패했습니다");
      }
   }
   
   
   @GetMapping(value="insertReply.bo", produces="application/json; charset=UTF-8") // json방식으로 처리하고, UTF-8형식을 갖겠다 라는것
   @ResponseBody
   public String insertReply(@ModelAttribute Reply r) {
      int result = bService.insertReply(r);
      ArrayList<Reply> list = bService.selectReply(r.getRefBoardId());
//         System.out.println(list);
      //out.print(list); // 한글이 인식안되고, list에 있는 reply를 string으로 나타내고 있음
      // print라는것이 string으로 반환해서 그럼
      
      
      // 같은버전이지만 다를수 있다?? 7/1 12:40분
      // 객체형식의 것을 보내고 싶을때에는 json을 이용해 보내야 함, map과 같은 형식임 key는 반드시 문자열로 사용 "", value는 char는 저장불가
      JSONArray array = new JSONArray(); 
      for(Reply reply : list) { // 객체배열중 하나를 json에 담아서, 그 json을 배열로 만듬
         JSONObject json = new JSONObject(); // {key:value}
         json.put("replyId", reply.getReplyId());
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
   public String updateReply(@ModelAttribute Reply r) {
      int result = bService.updateReply(r);
      return result == 1 ? "success" : "fail";
   }
   
   
// ------------------------------attachment---------------------------------- //
   
   ////////////////////////////////////////////////////////
   /////////////////// 첨부 사진 게시판 ///////////////////////
   ////////////////////////////////////////////////////////
   @GetMapping("list.at")
   public String selectAttmList(@RequestParam(value = "page", defaultValue="1") int currentPage, Model model, HttpServletRequest request) {
      
      int listCount = bService.getListCount(2); // 인자안에 보드에 대한 타입 (2니까 포토)
      PageInfo pi = Pagination.getPageInfo(currentPage, listCount, 9); // 3번째 인자에 boardLimit
      
      ArrayList<Board> bList = bService.selectBoardList(pi, 2);
      ArrayList<Attachment> aList = bService.selectAttmBoardList(null); // null을 집어넣는 이유는 상세보기를 만들어놓고 bId를 이용해 조회하기 위해
      
      if(bList != null) {
         model.addAttribute("pi", pi);
         model.addAttribute("bList", bList);
         model.addAttribute("aList", aList);
         model.addAttribute("loc", request.getRequestURI()); // view에서의 loc를 이용하기 위해 requestServlet을 추가해 uri가져오기 (원래는 spring에선 request가 대신 해주는데 여기선 이렇게 추가해야함)
         
         return "attmList";
      } else {
         throw new BoardException("첨부파일 게시글 조회를 실패하였습니다.");
      }
   }
   
   @GetMapping("writeAttm.at")
   public String writeAttm() {
      return "writeAttm";
   }
   
   // StandardServletMultipartResolver : 라이브러리를 다운받지 않아도 됨, boot에선 해당 multipart file이 기본으로 저장되어있기 때문에 굳이 설정 안해도 됨
   @PostMapping("insertAttm.at") // <MultipartFile> :  파일 자체가 넘어갈 수 있게 해줌, 근데 사용하려면 enctype을 써주어야 함(writeAttm 에서 ㄱ), 설정이랑 라이브러리도 추가해야함(web.xml과 pom.xml에서 설정 정보 추가)
   public String insertAttm(@ModelAttribute Board b, @RequestParam("file") ArrayList<MultipartFile> files, HttpServletRequest request) { 
      String id = ((Member)request.getSession().getAttribute("loginUser")).getId();
      b.setBoardWriter(id);
      
      ArrayList<Attachment> list = new ArrayList<Attachment>(); // 멀티파트 파일로 받아온 애들을 attachement로 바꿔서 집어 넣을 곳
      for(int i = 0; i < files.size(); i++    ) {
         MultipartFile upload = files.get(i); // 여기서의 get은 ArrayList에서의 get
//         System.out.println(upload.getOriginalFilename()); // 파일 이름
         //if(!upload.getOriginalFilename().equals("")) { // 파일이름이 비워져있지 않으면 파일이 있다는 것, 내용이 비워져 있든 말든 가져옴
         if(upload != null && !upload.isEmpty()) { // 이렇게도 쓸 수 있음(근데 조금 다른게 파일 사이즈를 얘기하는것, 그래서 아무것도 들어가 있지 않은 파일을 넘기면 가져오지 않음)
            //System.out.println(upload); 
            String[] returnArr = saveFile(upload); // request가 필요없음
            
            Attachment a = new Attachment();
            a.setOriginalName(upload.getOriginalFilename());
            a.setRenameName(returnArr[1]);
            a.setAttmPath(returnArr[0]);
            
            list.add(a);
         }
      }
      
      for(int i = 0; i <list.size(); i++) {
         Attachment a = list.get(i);
         if(i == 0) {
            a.setAttmLevel(0);
         } else {
            a.setAttmLevel(1);
         }
      }
      
      int result1 = 0; // result1 = Board result 결과, title, content, write는 있지만 boardType이 없음
      int result2 = 0; // result2 = Attachment result 결과
      //System.out.println(list);
      if(list.isEmpty()) {
         b.setBoardType(1);
         result1 = bService.insertBoard(b);
      } else {
         b.setBoardType(2);
         result1 = bService.insertBoard(b);
         for(Attachment a : list) { 
            a.setRefBoardId(b.getBoardId());
         }
         result2 = bService.insertAttm(list); // currentValue를 사용하는것은 위험(혹시 동시에 저장되면 seq가 더올라감) 그래서 변수에 담아서 할것임.
      }
      
      // result1은 무조건 1개고, result2는 여러개니까(0개 일수도 있음)
      if(result1 + result2 == 1 + list.size()) {
         if(result2 == 0) { // 첨부파일 게시판이 없을 때 (0개 일 때)
            return "redirect:list.bo";
         } else {
            return "redirect:list.at";
         }
      } else {
         for(Attachment a : list) {
            deleteFile(a.getRenameName()); // 여기더 request 필요없음
         }
         throw new BoardException("첨부파일 게시글 작성을 실패했습니다");
      }
   
   }   
   
   
   public String[] saveFile(MultipartFile upload) { // 인자로 request가 필요 없음
//      String savePath = request.getSession().getServletContext().getRealPath("resources") + "\\uploadFiles"; // 여기서 \를 2개쓴 이유는 \n은 줄바꿈이기 때문에 \\로 써야 \로 인식함
      String savePath = "C:\\uploadFiles";
      
      File folder = new File(savePath);
      if(!folder.exists()) { // 그 자리에 폴더가 없으면
         folder.mkdir(); // 해당 폴더를 만들어 달라는 것(make directory 의 줄임말)
      } // 근데 같은이름의 다른내용팔이 들어어오면 덮어씌워지거나 해서, 겹치지 않게 rename시켜야 함(내가 집어넣을떄에 대한 시간을 넣으면 좋음(시 분 초 (밀리세컨, 불안하면 random number까지)
      
      SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssSSS");
      int ranNum = (int)(Math.random()*100000);
      String originFileName = upload.getOriginalFilename();      // substring : 문자열 일부 추출(.에대한 마지막 위치 = 확장자)
      String renameFileName = sdf.format(new Date()) + ranNum + originFileName.substring(originFileName.lastIndexOf(".")); // sql Date는 기본생성자 사용할 수 없어서, util Date 써야함
      
      // 복사붙여넣기 하는 코드
      String renamePath = folder + "\\" + renameFileName;
      try {
         upload.transferTo(new File(renamePath));
      } catch (Exception e) {
         e.printStackTrace();
         System.out.println("파일 전송 에러 : " + e.getMessage());
      }
      
      String[] returnArr = new String[2];
      returnArr[0] = savePath;
      returnArr[1] = renameFileName;
      
      return returnArr;
      
   }
   
   public void deleteFile(String fileName) { // 여기도 request 필요없음
      String savePath = "C:\\uploadFiles";
      File f = new File(savePath + "\\" + fileName);
      if(f.exists()) {
         f.delete();
      }
   }
   
   @GetMapping("selectAttm.at")
   public String selectAttm(@RequestParam("bId") int bId, @RequestParam("page") int page, HttpSession session, Model model) { // 글도 가져고오고, 그 글에 포함된 사진들도 가져올것임(둘다 공톡적으로 필요한건 글번호!)
      
      
      Member loginUser = (Member)session.getAttribute("loginUser");
      String id = null;
      if(loginUser != null) {
         id = loginUser.getId();
      }
      Board b = bService.selectBoard(bId, id);
      ArrayList<Attachment> list = bService.selectAttmBoardList((Integer)bId); // int는 null을 받을수 없어서 wrapper클래스로 만들어줌
      
      if(b != null) {
         model.addAttribute("b", b);
         model.addAttribute("list", list);
         model.addAttribute("page", page);
         return "attmDetail";
      } else {
         throw new BoardException("첨부파일 게시글 상세보기를 실패하였습니다.");
      }
   }
   
   @PostMapping("updateForm.at")
   public String updateAttmForm(@RequestParam("boardId") int bId, @RequestParam("page") int page, Model model) {
      Board b = bService.selectBoard(bId, null);
      ArrayList<Attachment> list = bService.selectAttmBoardList((Integer)bId);
      
      model.addAttribute("b",b);
      model.addAttribute("list", list);
      model.addAttribute("page", page);
      return "attm/edit";
   }

   @PostMapping("updateAttm.at")
   public String updatetAttm(@ModelAttribute Board b, @RequestParam("page") int page, HttpServletRequest request, RedirectAttributes ra,
                           @RequestParam("deleteAttm") ArrayList<String> deleteAttm, @RequestParam("file") ArrayList<MultipartFile> files) {
      /*
       * 1. 새 파일 o
       *    (1) 기존 파일 모두 삭제 -->  insert + delete(all)
       *          새 파일 중에서 level 0, 1 지정
       *    (2) 기존 파일 모두 삭제 -->  insert + delete
       *          삭제할 파일의 level 검사 후, 해당 파일의 레벨이 0이면 기전 파일의 레벨을 0으로 수정
       *    (3) 기존 파일 모두 유지 -->  insert
       * 2. 새 파일 x
       *    (1) 기존 파일 모두 삭제 -->  delete(all)
       *          일반 게시판으로 이동
       *    (2) 기존 파일 모두 삭제 -->  delete
       *          삭제할 파일의 level 검사 후, 해당 파일의 레벨이 0이면 기전 파일의 레벨을 0으로 수정
       *    (3) 기존 파일 모두 유지 -->  board만 수정
       * */
      
      b.setBoardType(2);
      
      ArrayList<Attachment> list = new ArrayList<Attachment>();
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
      
      ArrayList<String> delRename = new ArrayList<String>(); // 삭제할 파일에 대한 이름
      ArrayList<Integer> delLevel = new ArrayList<Integer>();
      for(String rename : deleteAttm) {
         if(!rename.equals("none")) {
            String[] split = rename.split("/");
            delRename.add(split[0]);
            delLevel.add(Integer.parseInt(split[1]));
         }
      }
      
      int deleteAttmResult = 0;
      boolean existBeforeAttm = true; // 기존에 있는 파일이 존재 하니?
      if(!delRename.isEmpty()) { // 삭제한다고 들어온게 있을 때 , db에 가서 삭제한다는 것
         deleteAttmResult = bService.deleteAttm(delRename);
         if(deleteAttmResult > 0) {
            for(String rename : delRename) {
               deleteFile(rename);
            }
         }
                  // deleteAttm = view에서 deleteAttm에 전달한 것, none이나 rename, level이 들어옴(삭제 on만 들어가는거 아님) 
         if(delRename.size() == deleteAttm.size()) { // 내가 원래 집어넣은 파일을 다 삭제 했을 때 라는 뜻(왜나면 기존에 넣은것과, on버튼을 누른것의 갯수가 같다는 것이니까)
            existBeforeAttm = false;
            if(list.isEmpty()) { // 만약 새파일도 없으면
               b.setBoardType(1); // 일반 게시판으로 넘어가겠다
            }
         }else { // 일부만 삭제할 때
            for(int level : delLevel) {
               if(level == 0) {
                  bService.updateAttmLevel(b.getBoardId());
                  break;
               }
            }
         }
      }
      
      for(int i = 0; i < list.size(); i++) { // 새롭게 집어넣을 파일들이 list가 들어가 있는데,
         Attachment a = list.get(i);
         a.setRefBoardId(b.getBoardId());
         
         if(existBeforeAttm) { // 기존에 있던 파일이 존재한다는 뜻
            a.setAttmLevel(1);
            
         } else {
           if(i == 0) {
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
      
      // 이건 정확하게 비교 한거
      if(updateBoardResult + updateAttmResult == list.size() + 1) {
         if(delRename.size() == deleteAttm.size() && updateAttmResult == 0) {
            return "redierct:list.bo";
         } else {
            ra.addAttribute("bId", b.getBoardId());
            ra.addAttribute("page", page);
            return "redirect:selectAttm.at";
         }
      } else {
         throw new BoardException("첨부파일 게시글수정을 실패하였습니다.");
      }
      
   }

   // board 삭제(상태값을 바꾸는 것이니 update), board안에 들어가 있는 attm 삭제(이번엔 update로 진행)
   @PostMapping("delete.at")
   public String delete(@RequestParam("boardId") int bId, @RequestParam("page") int page, Model model) {
      int result1 = bService.deleteBoard(bId);
      int result2 = bService.statusNAttm(bId);
      
      
      if(result1 > 0 && result2 > 0) { // 이건 대충 비교한거, 걍 데이터가 있기만 하면 삭제하게
         return "redirect:list.at";
      } else {
         throw new BoardException("첨부파일 게시글 삭제를 실패했습니다.");
      }
   }
   
   @GetMapping(value="topList.bo")
   @ResponseBody // 진짜 데이터를 보낼꺼야! 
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
