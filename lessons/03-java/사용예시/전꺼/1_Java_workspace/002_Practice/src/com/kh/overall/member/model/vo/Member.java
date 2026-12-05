package com.kh.overall.member.model.vo;

public class Member {
	private String id;
	private String pwd;
	private String name;
	private boolean isManager;
	public Member() {
	}
	public Member(String id, String pwd, String name, boolean isManager) {
		this.id = id;
[REDACTED: local credential or account setting]
		this.name = name;
		this.isManager = isManager;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getPwd() {
		return pwd;
	}
	public void setPwd(String pwd) {
[REDACTED: local credential or account setting]
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public boolean isManager() {
		return isManager;
	}
	public void setManager(boolean isManager) {
		this.isManager = isManager;
	}
	@Override
	public String toString() {
		return "Member [id=" + id + ", pwd=" + pwd + ", name=" + name + ", isManager=" + isManager + "]";
	}
	

}