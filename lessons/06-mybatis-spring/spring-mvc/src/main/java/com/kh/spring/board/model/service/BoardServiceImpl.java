package com.kh.spring.board.model.service;

import java.util.ArrayList;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kh.spring.board.model.dao.BoardDAO;
import com.kh.spring.board.model.vo.Attachment;
import com.kh.spring.board.model.vo.Board;
import com.kh.spring.board.model.vo.PageInfo;
import com.kh.spring.board.model.vo.Reply;

@Service("bService")
public class BoardServiceImpl implements BoardService{
	
	@Autowired
	private SqlSessionTemplate sqlSession;
	
	@Autowired
	private BoardDAO bDAO;
	
	@Override
	public int getListCount(int i) {
		return bDAO.getListCount(sqlSession,i);
	}

	@Override
	public ArrayList<Board> selectBoardList(PageInfo pi, int i) {
		return bDAO.selectBoardList(sqlSession,pi,i);
	}

	@Override
	public Board selectBoard(int bId, String id) {
		Board b = bDAO.selectBoardList(sqlSession, bId);
		if(b != null) {
			if(id != null && !b.getBoardWriter().equals(id)) {
				int result = bDAO.updateCount(sqlSession, bId);
				if(result > 0) {
					b.setBoardCount(b.getBoardCount() +1);
				}
			}
		}
		return b;
	}

	@Override
	public int insertBoard(Board b) {
		return bDAO.insertBoard(sqlSession, b);
	}

	@Override
	public int updateBoard(Board b) {
		return bDAO.updateBoard(sqlSession,b);
	}

	@Override
	public int deleteBoard(int bId) {
		return bDAO.deleteBoard(sqlSession,bId);
	}

	@Override
	public ArrayList<Attachment> selectAttmBoardList(Integer bId) {
		return bDAO.selectAttmBoardList(sqlSession,bId);
	}

	@Override
	public int insertAttm(ArrayList<Attachment> list) {
		return bDAO.insertAttm(sqlSession, list);
	}

	@Override
	public int deleteAttm(ArrayList<String> delRename) {
		return bDAO.deleteAttm(sqlSession,delRename);
	}

	@Override
	public void updateAttmLevel(int boardId) {
		bDAO.updateAttmLevel(sqlSession, boardId);
	}

	@Override
	public int statusNAttm(int bId) {
		return bDAO.statusNAttm(sqlSession,bId);
	}

	@Override
	public ArrayList<Reply> selectReply(int bId) {
		return bDAO.selectReply(sqlSession,bId);
	}

	@Override
	public int insertReply(Reply r) {
		return bDAO.insertAttm(sqlSession, r);
	}

	@Override
	public int deleteReply(int rId) {
		return bDAO.deleteReply(sqlSession,rId);
	}

	@Override
	public int updateReply(Reply r) {
		return bDAO.updateReply(sqlSession,r);
	}

	@Override
	public ArrayList<Board> topList() {
		return bDAO.topList(sqlSession);
	}

}
