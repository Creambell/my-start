package com.kh.spring.admin.model.service;

import java.util.ArrayList;
import java.util.HashMap;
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
public class AdminServiceImple implements AdminService{
	
	@Autowired
	private AdminMapper aMapper;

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
		return aMapper.getListCount(1);
	}

	@Override
	public ArrayList<Board> selectBoardList(PageInfo pi, int i) {
		int offset = (pi.getCurrentPage()-1)*pi.getBoardLimit();
		RowBounds rowBounds = new RowBounds(offset, pi.getBoardLimit());
		return aMapper.selectBoardList(rowBounds, i);
	}

	@Override
	public int updateBoardStatus(HashMap<Object, Object> map) {
		return aMapper.updateBoardStatus(map);
	}

	@Override
	public ArrayList<Attachment> selectAttmList() {
		return aMapper.selectAttmList();
	}

	@Override
	public int updateAttmStatus(HashMap<Object, Object> map) {
		return aMapper.updateAttmStatus(map);
	}

	
//	@Override
//	public ArrayList<HashMap<String, Object>> selectMyBoardList(String id) {
//		return aMapper.selectMyBoardList(id);
//	}
}
