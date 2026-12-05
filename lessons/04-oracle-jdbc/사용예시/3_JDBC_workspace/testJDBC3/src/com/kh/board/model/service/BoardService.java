package com.kh.board.model.service;

import static common.JDBCTemplate.*;

import java.sql.Connection;
import java.util.ArrayList;

import com.kh.board.model.dao.BoardDAO;
import com.kh.board.model.vo.Board;
import com.kh.view.View;

public class BoardService {

	private BoardDAO bDAO = new BoardDAO();
	
	public ArrayList<Board> selectAll() {
		Connection conn = getConnection();
		ArrayList<Board> list = bDAO.selectAll(conn);
		
		
		return list;
	}

	public int insertBoard(Board b) {
		Connection conn = getConnection();
		int result = bDAO.insertBoard(conn,b);
		
		if(result > 0) {
			commit(conn);
		}else {
			rollback(conn);
		}
		
		return result;
	}

	public Board selectOne(int bNo) {
		Connection conn = getConnection();
		Board b = bDAO.selectOne(conn,bNo);
		return b;
	}

	public int updateBoard(int bNo, String column, String update) {
		Connection conn = getConnection();
		int result = bDAO.updateBoard(conn,bNo,column,update);
		if(result > 0) {
			commit(conn);
		}else {
			rollback(conn);
		}
		return result;
	}

	public int deleteBoard(int bNo) {
		Connection conn = getConnection();
		int result = bDAO.deleteBoard(conn, bNo);
		if(result > 0) {
			commit(conn);
		}else {
			rollback(conn);
		}
		return result;
	}

}
