package com.kh.spring.member.model.dao;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.ibatis.annotations.Mapper;

import com.kh.spring.member.model.vo.Member;

@Mapper
public interface MemberMapper {
// 이 interface가 spring에서 쓰이기 위해서는 @Mapper를 작성해야 Mapper 역할을 함
	// 이제 memberMapper의 쿼리문 id는 메소드명이 들어가게 됨
	Member login(Member m);

	int insertMember(Member m);

	int checkId(String id);

	int checkNickName(String nickName);

	ArrayList<HashMap<String, Object>> selectMyList(String id);

	int updateMember(Member m);

	int updatePassword(HashMap<String, String> map);

	int deleteMember(String id);

}
