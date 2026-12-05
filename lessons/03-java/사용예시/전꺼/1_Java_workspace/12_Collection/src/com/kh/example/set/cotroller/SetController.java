package com.kh.example.set.cotroller;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.TreeSet;

import com.kh.example.set.model.compare.DogComparator;
import com.kh.example.set.model.compare.SetComparator;
import com.kh.example.set.model.vo.Dog;

public class SetController {
	public void doSet() {
		HashSet<String> set = new HashSet<>(); // 타입 추론 (안에 적어도 상관없음 버전17이라)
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
		
		dogSet.add(new Dog("뭉치", 3.4));
		System.out.println(dogSet);
		
		
		
		// LinkedHashSet : 순서가 유지되는 Set
		Set<String> set2 = new LinkedHashSet<String>();
		set2.add("초코");
		set2.add("콩이");
		set2.add("두부");
		set2.add("초코");
		System.out.println("set2 : " + set2); // 중복저장x 순서유지o
		
		set2.add("로이");
		set2.add("공주");
		set2.add("왕자");
		set2.add("조이");
		System.out.println("set2 : " + set2);
		
		
		// TreeSet : 자동 정렬해주는 Set 오름차순해줌
		Set<String> set3 = new TreeSet<String>(set2);
		System.out.println("set3 : " + set3);
		
		Set<Dog> dogSet2 = new TreeSet<Dog>(dogSet);
		System.out.println(dogSet2);
		
		TreeSet<String> set4 = new TreeSet<String>(new SetComparator());
		set4.addAll(set2);
		System.out.println("set4 : " + set4);
		
		TreeSet<Dog> dogSet3 = new TreeSet<Dog>(new DogComparator());
		dogSet3.addAll(dogSet2);
		dogSet3.add(new Dog("초롱", 3.4));
		System.out.println(dogSet3);
		
		// 1. list화 하기
		System.out.println("1. Set의 데이터를 List에 옮기기");
		List<String> list = new ArrayList<String>(set4);
		for(int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i));
		}
		System.out.println();
		
		System.out.println("2. Iterator 이용하기");
		Iterator<String> it = set4.iterator();
		while(it.hasNext()) { 
			String next = it.next();
			System.out.println(next);
		}
		
		while(it.hasNext()) {
			System.out.println("re : " + it.next());
		}
		
		System.out.println("3. ListIterator 이용하기");
		ListIterator<String> lit = list.listIterator();
		while(it.hasNext()) {
			System.out.println(lit.next());
		}
		while(lit.hasPrevious()) {
			System.out.println(lit.previous());
		}
		
		
		
		
	}

}
