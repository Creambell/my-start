package com.kh.example.practice4.run;

import com.kh.example.practice4.model.vo.Book;

public class Run {
	public static void main(String[] args) {
		Book b1 = new Book();
		b1.inform();
		
		Book b2 = new Book("피노키오", "천재교육", "홍길동");
		b2.inform();
		
		Book b3 = new Book("피노키오", "천재교육", "홍길동", 2000, 0.2);
		b3.inform();
	}
}
