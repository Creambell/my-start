package com.kh.spring.member.model.service;

import java.util.ArrayList;
import java.util.HashMap;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kh.spring.member.model.dao.MemberDAO;
import com.kh.spring.member.model.vo.Member;

//@Service //ioc 는 di와 함께사용해야합니다.
@Service("mService")
public class MemberServiceImpl implements MemberService{
	@Autowired
	private SqlSessionTemplate sqlSession;
	
	@Autowired
	private MemberDAO mDAO;
	
	@Override
	public Member login(Member m) {
		Member loginUser = mDAO.login(sqlSession,m);
		return loginUser;
	}
	@Override
	public int insertMember(Member m) {
		return mDAO.insertMember(sqlSession,m);
	}
	@Override
	public ArrayList<HashMap<String, Object>> selectMyList(String id) {
		return mDAO.selectMyList(sqlSession,id);
	}
	@Override
	public int updateMember(Member m) {
		return mDAO.updateMember(sqlSession,m);
	}
	@Override
	public int updatePassword(HashMap<String, String> map) {
		return mDAO.updatePassword(sqlSession, map);
	}
	@Override
	public int deleteMember(String id) {
		return mDAO.deleteMember(sqlSession,id);
	}
	@Override
	public int checkId(String id) {
		return mDAO.checkId(sqlSession,id);
	}
	@Override
	public int checknickName(String nickName) {
		return mDAO.checknickName(sqlSession,nickName);
	}
	
	
	
}
