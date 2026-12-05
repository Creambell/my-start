package com.kh.test;

import java.util.ArrayList;
import com.kh.test.model.vo.Student;

public class Test {
	public static void main(String[] args) {
		ArrayList<Student> list = new ArrayList<Student>();
		list.add(new Student("강건강", 84));
		list.add(new Student("남나눔", 78));
		list.add(new Student("도대남", 96));
		list.add(new Student("류라라", 67));

		for(int i = 0; i < list.size(); i++) { // ArrayList에선 length가 없다 size메소드를 써야함
			Student s = list.get(i);
			System.out.println(s);
		}
	}
}

//1) Test클래스 8번째 줄 : 참조 변수 list에 ArrayList객체 생성
//
//ArrayList<Student> list = new ArrayList<Student>();
//
//2) Test클래스 9~12번째 줄 : Student클래스에 String, int를 받는 매개변수 생성자 정의
//
//(Student 클래스)
//
//public Student(String name, int score){
//
//this.name = name;
//
//this.score = score;
//
//}
//
//3) Test클래스 14번째 줄 : ArrayList의 크기를 가져오기 위해 size() 사용
//
//for(int i = 0; i < list.size(); i++){
//
//4) Student클래스 : Test클래스의 16번째 줄에서 참조 변수 s를 출력해도 객체의 내용이 나오도록 toString() 오버라이딩
//
//@Override
//
//public String toString(){
//
//return name + " 학생의 점수 : " + score + "점";
//
//}​