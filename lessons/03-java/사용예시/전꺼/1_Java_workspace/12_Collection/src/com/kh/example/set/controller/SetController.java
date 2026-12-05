package com.kh.example.set.controller;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.TreeSet;

import com.kh.example.set.compare.SetComparator;
import com.kh.example.set.model.compare.DogComparator;
import com.kh.example.set.model.vo.Dog;

public class SetController {
	public void doSet()	{
		HashSet<String> set = new HashSet<>(); // 타입 추론 (앞에있는 것을 보고 뒤에있는 것이 추론해서 넣겠다(그래서 비워나도 상관없음)
											// 문제는 그 이전에 만든 코드 같은거는 에러가 날수있음(그래서 웬만하면 뒤에거 까지 쓰는걸 추천)
		set.add("깜찍");
		set.add("뭉치");
		set.add("나나");
		System.out.println("set : " + set);
		
		set.add("뭉치");
		System.out.println("set : " + set);
		
		HashSet<Dog> dogSet = new HashSet<Dog>();
		dogSet.add(new Dog("깜찍", 2.2));
		dogSet.add(new Dog("뭉치", 3.4));
		dogSet.add(new Dog("나나", 8.2));
		System.out.println(dogSet);
		
		dogSet.add(new Dog("뭉치", 3.4)); //dog에는equals 오버라이딩이 안되서 뭉치가 한번 더들어감
		// 이젠 오버라이딩 해서 뭉치 안들감
		System.out.println(dogSet);
	
		// LinkedHashSet : 순서가 유자되는 Set
		Set<String> set2 = new LinkedHashSet<String>();
		set2.add("초코");
		set2.add("콩이");
		set2.add("두부");
		set2.add("초코");
		System.out.println("set 2 : " + set2); // 중복저장은 안되지만 순서는 되는게 LinkedSet
		
		set2.add("로이");
		set2.add("공주");
		set2.add("왕자");
		set2.add("조이");
		System.out.println("set 2 : " + set2);
		
		// TreeSet : 자동 정렬해주는 Set
		Set<String> set3 = new TreeSet<String>(set2);
		System.out.println("set 3 : " + set3); // String 안에 comparable통해서 오름차순으로 세워짐
												// DogSet은 안됨
		
		Set<Dog> dogSet2 = new TreeSet<Dog>(dogSet);
		System.out.println(dogSet2);
		
		TreeSet<String> set4 = new TreeSet<String>(new SetComparator());
		set4.addAll(set2);
		System.out.println("set 4 : " + set4);
		
		TreeSet<Dog> dogSet3 = new TreeSet<Dog>(new DogComparator());
		dogSet3.addAll(dogSet2);
		dogSet3.add(new Dog("초롱", 3.4));
		System.out.println(dogSet3);
		
		
	
		// 1. list화 하기
		
		// Set 안의 elements 차례대로 뽑긴
		System.out.println("1. Set의 데이터를 List에 옮기기");
		List<String> list = new ArrayList<String>(set4);
		for(int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i));
		}
		
		System.out.println();
		
		System.out.println("2. Iterator 이용하기"); //Map할때 또나옴(Map이 ㅈ나 많이 사용 됨 Set을 젤 안씀)
		Iterator<String> it = set4.iterator(); // 주머니의 손 역할
		while(it.hasNext()) {
			String next = it.next();
			System.out.println(next);
		}
		
		System.out.println("3. ListIterator 이용하기");
		ListIterator<String> lit = list.listIterator();
		while(lit.hasNext()) {
			System.out.println(lit.next());
		}
		while(lit.hasPrevious()) {
			System.out.println(lit.previous());
		}
		
		
		

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	}
}
