package com.kh.view;

import java.util.ArrayList;
import java.util.Scanner;

import com.kh.board.controller.BoardController;
import com.kh.board.model.vo.Board;
import com.kh.member.controller.MemberController;
import com.kh.member.model.vo.Member;

public class View {
	private Scanner sc = new Scanner(System.in);
	private static Member mem = null; // 로그인이 되어있는지 확인하는곳
//static로 view에 null값이 안들어가게 공유시킵니다.
//static를 빼주면 공유를 못해주기때문에 셀렉문만 실행되고 null값유지로 로그인이 안됩니다.
	
	public void mainMenu() { // 로그인을 위해 회원단,게시판단을 제작
		MemberController mc = new MemberController();
		BoardController bc = new BoardController();
		
		int select = 0;
		do {
			System.out.println("\n*** 게시판 프로그램 ***\n");
			
			if(mem == null) {
				System.out.println("1. 로그인");
				System.out.println("0. 프로그램 종료");
				System.out.println("번호 선택 :");
				select = Integer.parseInt(sc.nextLine());
				
				switch(select) {
				case 1: mc.login(); 
					break;
				case 0 : System.out.println("프로그램을 종료합니다."); mc.exitProgram();
					break;
				default : System.out.println("잘못된 번호입니다. 다시 입력해주세요.");
				}
			} else {
				System.out.println("1. 로그아웃");
				System.out.println("2. 글 목록 조회");
				System.out.println("3. 게시글 상세 조회");
				System.out.println("4. 글 쓰기");
				System.out.println("5. 글 수정");
				System.out.println("6. 글 삭제");
				System.out.println("0. 프로그램 종료");
				System.out.println("번호 선택 : ");
				select = Integer.parseInt(sc.nextLine());
				
				switch(select) {
				case 1 : System.out.println("<<로그아웃>>"); mem = null; 
					break;
				case 2 : bc.selectAll();
					break;
				case 3 : bc.selectOne();
					break;
				case 4 : bc.insertBoard(); 
					break;
				case 5 : bc.updateBoard(); 
					break;
				case 6 : bc.deleteBoard();
					break;
				case 0 : System.out.println("프로그램을 종료합니다.");break;
				default : System.out.println("잘못된 번호입니다. 다시 입력해주세요.");
				}
				
			}
			
		}while(select !=0);
		
		
	}

	public Member inputLogin() {
		System.out.println("---- 로그인 ----");
		System.out.print("ID : ");
		String id = sc.nextLine();
		System.out.println("PW : ");
		String pw = sc.nextLine();
		
		Member m = new Member();
		m.setMemberId(id);
		m.setMemberPwd(pw);
		return m;
	}

	public static void displayLoginSuccess(Member m) {
		mem = m; // view에서 mem은 로그인확인여부를 위한 기본null값이예요
		//여기에 컨트롤라-서비스-dao에서 만들어준 로그인정보를 m에 담아 넣어줬어요.
		System.out.println(mem.getMemberId()+" 님, 환영해요");
		
	}

	public static void displayError(String string) {
		System.out.println("서비스 요청 실패 : " + string);
		
	}

	public void selectAll(ArrayList<Board> list) {
		System.out.printf(" %-3s, %-15s, %-10s, %-15s\n",
						"BNO","TITLE","WRITER","CREATE_DATE");
		System.out.println("-----------------------------");
		for(Board b : list) { //향상된 포문 포이치문
			System.out.printf(" %-3s, %-15s, %-10s, %-15s\n",
							b.getbNo(),b.getTitle(),b.getWriter(),b.getCreateDate());
		}
	}

	public Board insertBoard() {
		System.out.print(" 제목 : ");
		String title = sc.nextLine();
		
		String str = null;//한줄씩 받아오는 용도
		String content = "";//
		
		System.out.println("------내용 입력(exit 입력시 종료)------");
		while(true) {
			str = sc.nextLine();
			
			if(str.toLowerCase().equals("exit"))break;
			
			content += str + "\n";
		}
		
		Board b = new Board();
		b.setTitle(title);
		b.setContent(content);
		b.setWriter(mem.getMemberId());
		
		return b;
	}

	public void displaySuccess(String string) {
		System.out.println("서비스 요청 성공 : " + string);
	}

	public int inputBNo() {
		System.out.print("글 번호 입력 :");
		return Integer.parseInt(sc.nextLine());
	}

	public static void selectOne(Board b) {
		System.out.println();
		System.out.println("=============================");
		System.out.println("글번호 : " + b.getbNo());
		System.out.println("제목 : "+b.getTitle());
		System.out.printf("작성자 :  %-10s 작성일 : %-15s\n" , b.getWriter(),b.getCreateDate());
		System.out.println("==============================");
		System.out.println(b.getContent());
		System.out.println("==============================");
		
			
	}

	public String getMemberId() {
		return mem.getMemberId();
		
	}

	public int updateMenu() {
		int sel = 0;
		while(true) {
			System.out.println("1. 제목 수정");
			System.out.println("2. 내용 수정");
			System.out.println("0. 메인 메뉴로 이동");
			System.out.print("번호 선택 :");
			sel = Integer.parseInt(sc.nextLine());
			
			switch(sel) {
			case 1: 
			case 2: 
			case 0: return sel;
			default : System.out.println("잘못 입력하셨습니다. 다시 입력해주세요");
			}
		}
	}

	public String updateTitle() {
		System.out.print("제목 : ");
		return sc.nextLine();
	}

	public String updateContent() {
		String str = null;
		String content = "";
		
		System.out.println("============내용 입력(exit 입력시 종료)========");
		while(true) {
			str = sc.nextLine();
					
			if(str.toLowerCase().equals("exit"))break;
			
			content += str + "\n";
		}
		return content;
	}

	public char deleteBoard() {
		System.out.println("정말 삭제하시겠습니까?(y/n) : ");
		return sc.nextLine().toUpperCase().charAt(0);
		
	}
}
