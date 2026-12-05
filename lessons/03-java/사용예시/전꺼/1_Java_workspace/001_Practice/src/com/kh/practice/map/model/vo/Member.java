package com.kh.practice.map.model.vo;

public class Member {
	private String password;
	private String name;
	
	public Member() {}
	public Member(String password, String name) {
[REDACTED: local credential or account setting]
		this.name = name;
	}
	
	public void setPassword(String password) {
[REDACTED: local credential or account setting]
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public String getPassword() {
		return password;
	}
	
	public String getName() {
		return name;
	}
	
	@Override
	public String toString() {
		return password + "(" + name + ")";
	}
}
