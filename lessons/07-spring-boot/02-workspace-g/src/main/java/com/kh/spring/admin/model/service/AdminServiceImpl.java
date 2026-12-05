package com.kh.spring.admin.model.service;

import java.util.ArrayList;
import java.util.Properties;

import org.apache.ibatis.session.RowBounds;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kh.spring.admin.model.dao.AdminMapper;
import com.kh.spring.board.model.vo.Attachment;
import com.kh.spring.board.model.vo.Board;
import com.kh.spring.board.model.vo.PageInfo;
import com.kh.spring.member.model.vo.Member;



@Service
public class AdminServiceImpl implements AdminService{
	
	@Autowired
	private AdminMapper aMapper;

	@Override
	public ArrayList<Board> selectBoards() {
		return aMapper.selectBoards();
	}

	@Override
	public ArrayList<Member> selectMembers() {
		return aMapper.selectMembers();
	}

	@Override
	public int updateInfo(Properties prop) {
		return aMapper.updateInfo(prop);
	}

	@Override
	public int getListCount(int i) {
		return aMapper.getListCount(i);
	}

	@Override
	public ArrayList<Board> selectBoardList(PageInfo pi, int i) {
		int offset = (pi.getCurrentPage() - 1) * pi.getBoardLimit();
		RowBounds rowBounds = new RowBounds(offset,pi.getBoardLimit());
		return aMapper.selectBoardList(i,rowBounds);
	}

	@Override
	public int updateBoardStatus(Board b) {
		return aMapper.updateBoardStatus(b);
	}

	@Override
	public ArrayList<Attachment> selectAttmList() {
		return aMapper.selectAttmList();
	}

	@Override
	public void updateAttmStatus(Board b) {
		aMapper.updateAttmStatus(b);
	}

	
}
