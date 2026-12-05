package com.kh.example.chap01_encapsulation;

public class Run {
	public static void main(String[] args) {
		Account a = new Account();
//		System.out.println(a.balance); // 잔액 접근
//		a.balance -= 20000; // 잔액 수정
//		System.out.println(a.balance);
		
		// 데이터 은닉화가 되지 않아서 외부에서 데이터 접근 가능 
		// => private
		a.displayBalance();
		
		a.deposit(1000000);
		a.displayBalance();
		
		a.withdraw(1500000);
		a.displayBalance();
		
//		a.balance -= 100000000;
		
		a.withdraw(10000);
		a.displayBalance();
	}
}
