package com.kh.member.model.service;

import static common.JDBCTemplate.getConnection;
import static common.JDBCTemplate.close;
import java.sql.Connection;

import com.kh.member.model.dao.MemberDAO;
import com.kh.member.model.vo.Member;

public class MemberService {
	
	private MemberDAO mDAO = new MemberDAO();

	public Member login(Member mem) { // select문 쓸거라서 커밋롤백은 안써요.
		Connection conn = getConnection();
		Member m = mDAO.login(conn,mem);
		return m;
	}

	public void exitProgram() {
		close(getConnection());
	}

}
