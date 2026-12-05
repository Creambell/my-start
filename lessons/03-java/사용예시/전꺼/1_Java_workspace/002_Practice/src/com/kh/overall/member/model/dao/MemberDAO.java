package com.kh.overall.member.model.dao;

import java.util.ArrayList;

import com.kh.overall.member.model.vo.Member;

public class MemberDAO {
	public ArrayList<Member> selectAll() {
		return null;
	    // 이 메소드는 Member 객체들을 담은 ArrayList를 반환합니다.
	}

	public boolean checkId(String id) {
		return false;
	    // 이 메소드는 문자열 타입인 id를 매개변수로 받아 처리하며, boolean 값을 반환합니다.
	}
	public void enroll(Member m) {
	    // 이 메소드는 Member 객체를 매개변수로 받아서 처리하며, 반환값이 없습니다(void).
	}
	public void updateMember(Member updateMember) {
	    // 이 메소드는 Member 객체를 매개변수로 받아서 처리하며, 반환값이 없습니다(void).
	}
	public void insertMember(ArrayList<Member> list) {
	    // 이 메소드는 Member 객체를 담은 ArrayList를 매개변수로 받아 처리하며, 반환값이 없습니다(void).
	}
	public void deleteMember(Member member) {
	    // 이 메소드는 Member 객체를 매개변수로 받아 처리하며, 반환값이 없습니다(void).
	}


}
