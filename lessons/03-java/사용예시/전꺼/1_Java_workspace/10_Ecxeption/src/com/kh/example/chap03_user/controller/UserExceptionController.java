package com.kh.example.chap03_user.controller;

import java.util.Scanner;

import com.kh.example.chap03_user.model.exception.MyException;

public class UserExceptionController {
	public void inputAge() {
		Scanner sc = new Scanner(System.in);
		System.out.println("나이를 입력하시오 : ");
		int age = sc.nextInt();
		
		try {
			checkAge(age);
		} catch (MyException e) {
			e.printStackTrace();
		}
	}
	
	public void checkAge(int age) throws MyException {
		if(age<19) {
			throw new MyException("입장 불가");
		} else {
			System.out.println("입장 가능");
		}
	}

}
