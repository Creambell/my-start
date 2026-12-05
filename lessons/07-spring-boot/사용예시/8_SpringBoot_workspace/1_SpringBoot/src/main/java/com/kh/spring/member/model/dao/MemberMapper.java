package com.kh.spring.member.model.dao;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.ibatis.annotations.Mapper;

import com.kh.spring.member.model.vo.Member;
	//dao역할 하는 매퍼: @Mapper 매핑 필요 

@Mapper
public interface MemberMapper {

	Member login(Member m);

	int insertMember(Member m);

	int checkId(String id);

	int checkNickName(String nickName);

	ArrayList<HashMap<String, Object>> selectMyList(String id);

	int updatePassword(HashMap<String, String> map);

	int deleteMember(String id);
	

}
