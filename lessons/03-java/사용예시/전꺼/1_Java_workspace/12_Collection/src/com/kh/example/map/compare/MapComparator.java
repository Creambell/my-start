package com.kh.example.map.compare;

import java.util.Comparator;

public class MapComparator implements Comparator<String>{

	@Override
	public int compare(String o1, String o2) {
		return -o1.compareTo(o2);
	}



}
