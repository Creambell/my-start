package com.kh.practice.map.controller;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeMap;

import com.kh.practice.map.model.vo.Member;

public class MemberController {
	
	private HashMap<String, Member> map = new HashMap<String, Member>();// HashMap 객체 생성

	public boolean joinMembership(String id, Member m) {
		if(!map.containsKey(id)) { // 전달 받은 id가 없다면 id와 m을 map에 추가 후 true 반환
			map.put(id, m);
			return true;
		} else {
			return false;// 있다면 false 값 반환
		}
	}
	
	public String logIn(String id, String password) {
		if(map.containsKey(id)) { // 전달 받은 id가 존재하는지 확인 후 존재하면 Member에 저장된 비밀번호와
			Member m = map.get(id);// 사용자가 입력한 비밀번호가 같은지 비교.
			String savedPw = m.getPassword();// 같다면 저장된 Member의 이름 반환, 그 외 모든 상황에는 null 반환
			
			if(savedPw.equals(password))
				return m.getName();
			else
				return null;
		}
		return null;
	}
	
	public boolean changePassword(String id, String oldPw, String newPw) {
		boolean existedId = map.containsKey(id);// 아이디가 존재하면서 저장된 비밀번호와 사용자가 입력한 비밀번호(oldPw)가
		
		Member m = map.get(id);
		String savedPw = m.getPassword();
		boolean existedPw = savedPw.equals(oldPw);
		
		if(existedId && existedPw) { // 같을 때 새로운 비밀번호로 바꾸고 true 반환, 아니라면 false 반환
			m.setPassword(newPw);
			return true;
		}
		
		return false;
	}
	
	public void changeName(String id, String newName) {
		Member m = map.get(id);//전달 받은 id를 통해 Member의 이름을 새로 입력한 이름으로 변경
		m.setName(newName);
	}
	
	public TreeMap<String, String> sameName(String name) {
		TreeMap<String, String> same = new TreeMap<String, String>();// 전달 받은 name이 저장된 데이터의 이름과 같으면
		Set<String> set = map.keySet();// key로 오름차순 해주는 객체에 해당 id와 이름 저장 후 객체 반환
		Iterator<String> it = set.iterator();// 단, 엘리먼트 하나씩 뽑아내는 과정에서 keySet()을 쓸 것
		while(it.hasNext()) {
			String key = it.next();
			Member m = map.get(key);
			if(m.getName().equals(name)) {
				same.put(key, name);
			}
		}
		
		return same;
	}
}
