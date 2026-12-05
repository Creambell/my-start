package com.kh.example.chap01_String.controller;

import java.util.StringTokenizer;

public class StringController {
	public void method1() {
		String str1 = "java";
		String str2 = "java";
		String str3 = new String("java");
		
		
		
		System.out.println("str1과 str2의 주소는 같은가?" + (str1 == str2));
		System.out.println("str1과 str3의 주소는 같은가?" + (str1 == str3));
		
		System.out.println("str1과 str2의 주소는 같은가?" + str1.equals(str2));
		System.out.println("str1과 str3의 주소는 같은가?" + str1.equals(str3));
		
		System.out.println(str1);
		System.out.println(str3);
		
		// hashCode
		System.out.println("str1의 hashCode : " + str1.hashCode());
		System.out.println("str2의 hashCode : " + str2.hashCode());
		System.out.println("str3의 hashCode : " + str3.hashCode());
		
		System.out.println("str1의 실주소값 : " + System.identityHashCode(str1));
		System.out.println("str2의 실주소값 : " + System.identityHashCode(str2));
		System.out.println("str3의 실주소값 : " + System.identityHashCode(str3));
	}
	public void method2() {
		StringBuffer buffer1 = new StringBuffer();
		System.out.println("초기 buffer1의 수용량 : " + buffer1.capacity());
		System.out.println("buffer1에 들어있는 실제값 길이 : " + buffer1.length());
		
		
		StringBuffer buffer2 = new StringBuffer(100);
		System.out.println("초기 buffer2의 수용량 : " + buffer2.capacity());
		System.out.println("buffer2에 들어있는 실제값 길이 : " + buffer2.length());
		
		
		StringBuffer buffer3 = new StringBuffer("abc");
		System.out.println("초기 buffer3의 수용량 : " + buffer3.capacity());
		System.out.println("buffer3에 들어있는 실제값 길이 : " + buffer3.length());
		
		
		System.out.println("buffer3의 실주소값 : " + System.identityHashCode(buffer3));
		
		buffer3.append("abc");
		System.out.println("abc 추가 후의 buffer3 : " + buffer3);
		System.out.println("abc 추가 후의 buffer3 용량 : " + buffer3.capacity());
		System.out.println("abc 추가 후의 buffer3 길이 : " + buffer3.length());
		
		buffer3.append("def");
		System.out.println("def 추가 후의 buffer3 : " + buffer3);
		System.out.println("def 추가 후의 buffer3 용량 : " + buffer3.capacity());
		System.out.println("def 추가 후의 buffer3 길이 : " + buffer3.length());
		
		System.out.println("buffer3의 실주소값 : " + System.identityHashCode(buffer3));
		
		
		buffer3.insert(2, "zzz");
		System.out.println("인덱스2에 zzz 추가 후의 buffer3 : " + buffer3);
		
		buffer3.delete(2, 5); // 시작은 포함되지만 마지막은 포함 안됨 start <= index < end
		System.out.println("삭제 후의 buffer3 : " + buffer3);
		
		
		
		buffer3.reverse();
		System.out.println("reverse 후의 buffer3 : " + buffer3);
		
		
		StringBuffer sb = new StringBuffer("abc");
		sb.append("zzz").insert(2, "yy").reverse().delete(1, 3); // zcyyba
		// abc -> abczzz -> abyyczzz -> zzzcyyba -> zcyyba
		System.out.println(sb);
	}
	
	public void method3() {
		String str = "Hello World";
		
		
		// 1. charAt(index):char
		char ch = str.charAt(4);
		System.out.println(ch);
		
		// 2. concat(String str):String
		String concatStr = str.concat("!!!");
		System.out.println(concatStr);
		str += "!!!";
		System.out.println(str);
		
		// 3. equals(Object anObject):boolean
		System.out.println("concatStr.equals(str) : " + concatStr.equals(str));
		
		
		// 4. substring(int beginIndex):String
		// substring(int beginIndex, int endIndex):String
		System.out.println("str.substring(6) : " + str.substring(6));
		System.out.println("str.substring(0,4) : " + str.substring(0,4));
		
		
		// 5. replace(char oldChar, char newChar):String
		System.out.println("str.replace('l', 'e') : " + str.replace('l', 'e'));
		
		// 6. toUpperCase()/toLowerCase():String
		String upper = str.toUpperCase();
		String lower = str.toLowerCase();
		System.out.println("str.toUpperCase() : " + upper);
		System.out.println("str.toLowerCase() : " + lower);
		
		// 7. equalsIgnoreCase(String anotherString):boolean
		System.out.println(upper.equals(lower));
		System.out.println(upper.equalsIgnoreCase(lower));
		
		
		// 8. trim() : String 공백제거
		String str2 = "		Java";
		String str3 = "Java		";
		String str4 = "		Java";
		System.out.println(str2 + " : " + str2.trim() + "!");
		System.out.println(str3 + " : " + str3.trim() + "!");
		System.out.println(str4 + " : " + str4.trim() + "!");
		
		// 9. split(String str):String[]
		String splitStr = "Java, Oracle, JDBC, Front, Server, Framework";
		String[] splitArr = splitStr.split(", ");
		for(int i = 0; i < splitArr.length; i++) {
			System.out.println(splitArr[i]);
		}
		String splitStr2 = "Java|Oracle,JDBC-Front*Server Framework";
		String[] splitArr2 = splitStr2.split(", *-|");
		for(int i = 0; i < splitArr2.length; i++) {
			System.out.println(splitArr2[i]);
		}
		
		StringTokenizer st = new StringTokenizer(splitStr2, ", *-|");
		while(st.hasMoreTokens()) {
			System.out.println(st.nextToken());
		}
		
		
		
		
	}
	
}
	
	
	
	
	
	
	
	
	
	
	

