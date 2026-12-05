package com.kh.practice.map.controller;

import java.util.HashMap;
import java.util.TreeMap;

import com.kh.practice.map.model.vo.Member;

public class MemberController {
	private HashMap<String, Member> map = new HashMap<String, Member>();
	
	public boolean joinMembership(String id, Member m) {
		if(map.containsKey(id)) {
			return false;
		} else {
			map.put(id, m); 
			return true;
		}
	}
	public String login(String id, String password) {
		if(map.containsKey(id)) {
			Member m = map.get(id);
			String savePw = m.getPassword();
			if(password.equals(savePw)) {
				return m.getName();
			} else {
				return null;
			}
		} return null;
	}
/*	public boolean changePassword(String id, String oldPw, String newPw) {
		if() {
			
		}
	}
	public void changeName(String id, String newName) {
		
	}
	public TreeMap sameName(String name) {
		
	}
*/}
