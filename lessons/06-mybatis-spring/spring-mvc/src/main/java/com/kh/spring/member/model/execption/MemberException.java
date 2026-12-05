package com.kh.spring.member.model.execption;

public class MemberException extends RuntimeException { //unchecked인셉션-> try~catch를 안해도 되는 인셉션
	public MemberException() {}
	public MemberException(String msg) {super(msg);}
}
