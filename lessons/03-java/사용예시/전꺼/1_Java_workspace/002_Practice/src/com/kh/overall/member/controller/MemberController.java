package com.kh.overall.member.controller;

import com.kh.overall.member.model.dao.MemberDAO;
import com.kh.overall.member.model.vo.Member;

public class MemberController {

	// MemberDAO 객체를 나타내는 변수
	private MemberDAO md = new MemberDAO();

	// 로그인한 멤버를 나타내는 변수
	private Member loginMember;

	// id와 pwd를 받아 로그인한 멤버를 반환하는 메소드
	public Member login(String id, String pwd) {
		return loginMember;
	    // 구현 내용
	}

	// 멤버를 등록하는 메소드
	public void enroll(Member m) {
	    // 구현 내용
	}

	// 멤버 정보를 업데이트하는 메소드
	public void updateMember(Member updateMember) {
	    // 구현 내용
	}

	// 멤버를 삭제하는 메소드
	public void deleteMember(Member member) {
	    // 구현 내용
	}

	// 주어진 id가 유효한지 확인하는 메소드
	public boolean checkId(String id) {
		return false;
	    // 구현 내용
	}

}
