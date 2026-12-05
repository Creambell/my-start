package com.kh.example.animal.controller;

import com.kh.example.animal.model.vo.Animal;
import com.kh.example.animal.model.vo.Dog;
import com.kh.example.animal.model.vo.Snake;

public class AnimalController {
	public void method() {
		Animal a = new Animal("강아지", 9, 6.3);
//		System.out.println(a.inform());
		System.out.println(a.toString());
		System.out.println(a);
		
		Dog d = new Dog("말티즈", 1, 5.2, 50, "장모");
//		System.out.println(d.inform());
		System.out.println(d);
		
		
		Snake s = new Snake("방울뱀", 4, 10.2, "자모");
//		System.out.println(s.inform());
		System.out.println(s);
		
	}

}
