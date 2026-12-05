package com.kh.example.chap06_method.run;

import java.util.Arrays;

import com.kh.example.chap05_constructor.model.vo.User;
import com.kh.example.chap06_method.controller.MethodPratice;
import com.kh.example.chap06_method.model.vo.Trainee;

public class Run {
	public static void main(String[] args) {
		MethodPratice mp = new MethodPratice();
		mp.method1();
		
		int result = mp.method2();
		System.out.println(result);
		System.out.println(mp.method2());
		
		mp.method3("최민준");
		
		System.out.println(mp.method4("포카칩",2));
		
		
		double[] doubleArray = new double[3];
		System.out.println(Arrays.toString(doubleArray)); // [0.0 0.0 0.0]
		System.out.println("Run doubleArray : " + doubleArray);
		mp.method5(doubleArray);
		int result2 = mp.method5(doubleArray);
		System.out.println(result2);
		System.out.println(Arrays.toString(doubleArray)); // [99.9 0.0 0.0] 
		
		String[] stringArray = {"cheolsoo_kim", "김철수"};
		System.out.println("Run stringArray : " + stringArray);
		System.out.println("Run stringArray : " + Arrays.toString(stringArray));
		User resultUser = mp.method6(stringArray);
		System.out.println("Run user : " + resultUser);
		
		
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		
		
		
		
		
		
		
		Trainee t1 = new Trainee();
		System.out.println(t1.inform());
		
		Trainee t2 = new Trainee("아이고", 'S', "종일", 99.9);
		System.out.println(t2.inform());
		t2.setClassRoom('D');
		System.out.println(t2.inform());
		
		Trainee t3 = new Trainee("아이고", 'S', "종일", 99.9);
		t3.setName("이이이");
		Trainee.setScore(100);
		System.out.println(t3.inform());
		
		
		String name = t2.getName();
		System.out.println(name);
		
		
		
		
		
	}
}
