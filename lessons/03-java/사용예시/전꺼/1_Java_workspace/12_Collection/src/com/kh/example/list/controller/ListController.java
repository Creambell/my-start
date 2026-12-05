package com.kh.example.list.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.kh.example.list.model.compare.ListComparator;
import com.kh.example.list.model.vo.Student;

public class ListController {
	public void doList() {
		List l = new ArrayList();
		
		
		ArrayList<String> list = new ArrayList<String>();
		// add(E e) : boolean
		list.add(new String("테스트"));
		list.add("도대담");
		list.add("남나눔");
		System.out.println("list : " + list);
		
		list.add("하현호");
		System.out.println("list : " + list);
		System.out.println("현재 list에 담긴 element 개수 : " + list.size());
		
		list.add("문미미");
		System.out.println("list : " + list);
		System.out.println("현재 list에 담긴 element 개수 : " + list.size());
		
		// add(int index, E e):void
		list.add(0, "류라라");
		System.out.println("list : " + list);
		list.add(3, "강건강");
		System.out.println("list : " + list);
		
		
		// remove(int index):E
		// remove(Object o):boolean
		String pop = list.remove(1);
		System.out.println(pop);
		System.out.println("list : " + list);
		
		boolean remove1 = list.remove("강건강");  // String 에 있는 equals 때문에 오버라이딩 되서 지워짐
		System.out.println(remove1);
		System.out.println("list : " + list);
		
		boolean remove2 = list.remove("강건강");
		System.out.println(remove2);
		System.out.println("list : " + list);
		
		ArrayList<Student> studentList = new ArrayList<Student>();
		studentList.add(new Student("박보배", 100));
		studentList.add(new Student("강건강", 40));
		studentList.add(new Student("차청춘", 70));
		System.out.println(studentList);
		
		
		
		studentList.remove(new Student("박보배", 100));
		System.out.println(studentList);
		
		// 1. Collection 클래스 이용
		Collections.sort(list);
		System.out.println("list : " + list);
		// 2. List.sort() 메소드 이용
		list.sort(new ListComparator());
		System.out.println("list : " + list);
		
		Collections.sort(studentList);
		System.out.println(studentList);
		
		// set(int index, E e):E
		list.set(3, "박보배");
		System.out.println("list : " + list);
		
		// get(int index):E
		String s = list.get(2);
		System.out.println(s);
		
		// subList(int index1, int index2):List<E>
		List<String> subList = list.subList(2, 5);
		System.out.println(subList);
		
		
		// contains(Object o):boolean
		// indexOf(Object o):int
		System.out.println(list.contains("남나눔"));
		System.out.println(list.contains("차청춘"));
		System.out.println(list.indexOf("남나눔"));
		System.out.println(list.indexOf("차청춘"));
		
		
		
		// clear():void
		// isEmpty():boolean
		System.out.println("list : " + list);
		System.out.println("list가 비었나요? " + list.isEmpty());
		list.clear();
		System.out.println("list : " + list);
		System.out.println("list가 비었나요? " + list.isEmpty());
		
	}

}
