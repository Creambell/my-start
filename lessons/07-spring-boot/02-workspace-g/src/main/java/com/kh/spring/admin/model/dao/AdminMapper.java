package com.kh.spring.admin.model.dao;

import java.util.ArrayList;
import java.util.Properties;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.session.RowBounds;

import com.kh.spring.board.model.vo.Attachment;
import com.kh.spring.board.model.vo.Board;
import com.kh.spring.member.model.vo.Member;

@Mapper
public interface AdminMapper {

	ArrayList<Board> selectBoards();

	ArrayList<Member> selectMembers();

	int updateInfo(Properties prop);

	ArrayList<Board> selectBoardList(int i, RowBounds rowBounds);

	int getListCount(int i);

	int updateBoardStatus(Board b);

	ArrayList<Attachment> selectAttmList();

	void updateAttmStatus(Board b);


}
