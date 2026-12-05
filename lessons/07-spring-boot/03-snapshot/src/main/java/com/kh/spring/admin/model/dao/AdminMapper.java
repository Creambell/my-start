package com.kh.spring.admin.model.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Properties;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.session.RowBounds;

import com.kh.spring.board.model.vo.Attachment;
import com.kh.spring.board.model.vo.Board;
import com.kh.spring.member.model.vo.Member;

@Mapper
public interface AdminMapper {

	ArrayList<Member> selectMembers();

	int updateInfo(Properties prop);

	ArrayList<Board> selectBoardList(RowBounds rowBounds, int i);

	int getListCount(int i);

	int updateBoardStatus(HashMap<Object, Object> map);

	ArrayList<Attachment> selectAttmList();

	int updateAttmStatus(HashMap<Object, Object> map);

//	 ArrayList<HashMap<String, Object>> selectMyBoardList(String id);

}
