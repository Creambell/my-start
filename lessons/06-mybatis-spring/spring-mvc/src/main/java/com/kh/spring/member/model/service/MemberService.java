package com.kh.spring.member.model.service;

import java.util.ArrayList;
import java.util.HashMap;

import com.kh.spring.member.model.vo.Member;

public interface MemberService {

	Member login(Member m);

	int insertMember(Member m);

	ArrayList<HashMap<String, Object>> selectMyList(String id);

	int updateMember(Member m);

	int updatePassword(HashMap<String, String> map);

	int deleteMember(String id);
	
	int checkId(String id);

	int checknickName(String nickName);
	
}
