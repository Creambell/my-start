package com.kh.spring.admin.model.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Properties;

import com.kh.spring.board.model.vo.Attachment;
import com.kh.spring.board.model.vo.Board;
import com.kh.spring.board.model.vo.PageInfo;
import com.kh.spring.member.model.vo.Member;

public interface AdminService {

	ArrayList<Member> selectMembers();

	int updateInfo(Properties prop);

	ArrayList<Board> selectBoardList(PageInfo pi, int i);

	int getListCount(int i);

	int updateBoardStatus(HashMap<Object, Object> map);

	ArrayList<Attachment> selectAttmList();

	int updateAttmStatus(HashMap<Object, Object> map);

	//ArrayList<HashMap<String, Object>> selectMyBoardList(String id);

}
