package com.kh.example.set.model.compare;

import java.util.Comparator;

import com.kh.example.set.model.vo.Dog;

public class DogComparator implements Comparator<Dog> {
	
	
	
	@Override
	public int compare(Dog o1, Dog o2) {
		//				기준		대상 
		// 무게 내림차순, 만일 같은 무게면 이름 오름차순
		double stdWeight = o1.getWeight();
		double objWeight = o2.getWeight();
		
		if(stdWeight > objWeight) {
			return -1;
		} else if(stdWeight == objWeight) {
			return o1.getName().compareTo(o2.getName());
		} else {
			return 1;
		}
	}
	
}
