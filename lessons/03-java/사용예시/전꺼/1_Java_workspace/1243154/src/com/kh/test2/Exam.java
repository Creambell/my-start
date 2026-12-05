package com.kh.test2;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;

public class Exam {
	public static void main(String[] args) {
		HashSet<String> set = new HashSet<String>();
		set.add("문미미");
		set.add("박보배");
		set.add("송성실");
		set.add("윤예의");
		set.add("정재주");
		
		Scanner sc = new Scanner(System.in);
		System.out.print("검색할 이름을 입력하세요 : ");
		String input = sc.nextLine();
		boolean isExit = false;
		Iterator<String> it = set.iterator();
		while(it.hasNext()) {
			String name = it.next();
			if(name.equals(input)) {
				isExit = true;
				break;
			}
		}
		if(isExit) {
			System.out.println("존재하는 회원입니다.");
		} else {
			System.out.println("존재하지 않는 회원입니다");
		}
	}
}
