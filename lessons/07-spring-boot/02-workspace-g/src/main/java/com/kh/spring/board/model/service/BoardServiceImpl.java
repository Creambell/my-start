package com.kh.spring.board.model.service;

import java.util.ArrayList;

import org.apache.ibatis.session.RowBounds;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kh.spring.board.model.dao.BoardMapper;
import com.kh.spring.board.model.vo.Attachment;
import com.kh.spring.board.model.vo.Board;
import com.kh.spring.board.model.vo.PageInfo;
import com.kh.spring.board.model.vo.Reply;


@Service
public class BoardServiceImpl implements BoardService{
	
	@Autowired
	private BoardMapper bMapper;
	
	@Override
	public int getListCount(int i) {
		return bMapper.getListCount(i);
	}

	@Override
	public ArrayList<Board> selectBoardList(PageInfo pi, int i) {
		int offset = (pi.getCurrentPage() - 1)*pi.getBoardLimit();
		RowBounds rowBounds = new RowBounds(offset, pi.getBoardLimit());
		return bMapper.selectBoardList(i, rowBounds);
	}

	@Override
	public int insertBoard(Board b) {
		return bMapper.insertBoard(b);
	}

	@Override
	public Board selectBoard(int bId, String id) {
		Board b = bMapper.selectBoard(bId);
	      if(b != null) {
	         if(id != null && !b.getBoardWriter().equals(id)) {
	            int result = bMapper.updateCount(bId);
	            if(result > 0) {
	               b.setBoardCount(b.getBoardCount() +1);
	            }
	         }
	      }
	      return b;
	   }

	@Override
	public ArrayList<Reply> selectReply(int bId) {
		return bMapper.selectReply(bId);
	}

	@Override
	public int insertReply(Reply r) {
		return bMapper.insertReply(r);
	}

	@Override
	public int deleteReply(int rId) {
		return bMapper.deleteReply(rId);
	}

	@Override
	public int updateReply(Reply r) {
		return bMapper.updateReply(r);
	}

	@Override
	public int updateBoard(Board b) {
		return bMapper.updateBoard(b);
	}

	@Override
	public int deleteBoard(int bId) {
		return bMapper.deleteBoard(bId);
	}

	@Override
	public ArrayList<Attachment> selectAttmBoardList(Integer bId) {
		return bMapper.selectAttmBoardList(bId);
	}

	@Override
	public int insertAttm(ArrayList<Attachment> list) {
		return bMapper.insertAttm(list);
	}

	@Override
	public int deleteAttm(ArrayList<String> delRename) {
		return bMapper.deleteAttm(delRename);
	}

	@Override
	public void updateAttmLevel(int boardId) {
		bMapper.updateAttmLevel(boardId);
	}

	@Override
	public int statusNAttm(int bId) {
		return bMapper.statusNAttm(bId);
	}

	@Override
	public ArrayList<Board> topList() {
		return bMapper.topList();
	}


}
