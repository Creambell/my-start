package comkh.example.array;

import java.util.Arrays;
import java.util.Scanner;

public class B_ArrayCopy {
	public void method1() {
		int[] originArr = {1, 2, 3, 4, 5};
		System.out.println(originArr);
		System.out.println(Arrays.toString(originArr));
		int[] copyArr = originArr; // 얕은 복사
		System.out.println(copyArr);
		System.out.println(Arrays.toString(copyArr));
		
		originArr[0] = 99;
		System.out.println(Arrays.toString(originArr));
		System.out.println(Arrays.toString(copyArr));
		
		originArr[4] = -99;
		System.out.println(Arrays.toString(originArr));
		System.out.println(Arrays.toString(copyArr));
	}
	
	
	public void method2() {
		int[] originArr = {1, 2, 3, 4, 5};
		int[] copyArr = new int[10];
		
		System.out.println("originArr : " + originArr );
		System.out.println(Arrays.toString(originArr));
		System.out.println("copyArr : " + copyArr );
		System.out.println(Arrays.toString(copyArr));
		// for문을 이용한 깊은 복사 
		for(int i = 0; i < originArr.length; i++) {
			copyArr[i] = originArr[i];
		}	
		
		System.out.println();
		System.out.println("originArr : " + originArr );
		System.out.println(Arrays.toString(originArr));
		System.out.println("copyArr : " + copyArr );
		System.out.println(Arrays.toString(copyArr));
	
		originArr[0] = 99;
		System.out.println("originArr : " + originArr );
		System.out.println(Arrays.toString(originArr));
		System.out.println("copyArr : " + copyArr );
		System.out.println(Arrays.toString(copyArr));
		System.out.println();
		
		copyArr[4] = -99;
		System.out.println("originArr : " + originArr );
		System.out.println(Arrays.toString(originArr));
		System.out.println("copyArr : " + copyArr );
		System.out.println(Arrays.toString(copyArr));
	}
	public void method3() {
		int[] originArr = {1, 2, 3, 4, 5};
		int[] copyArr = new int[10];
		
		System.out.println("originArr : " + originArr );
		System.out.println(Arrays.toString(originArr));
		System.out.println("copyArr : " + copyArr );
		System.out.println(Arrays.toString(copyArr));
		
		
		// System.arraycopy()를 이용한 깊은 복사
		// System.arraycopy(src, srcPos, dest, destPos, length);
		// 					외부로부터 값을 전달 받는 부분 : 매개변수(인자)
		//		src		: 원본 배열
		//		srcPos	: 원본 배열에서 복사를 시작할 위치
		//		dest	: 복사 배열
		//		destPos	: 복사 배열에서 붙여넣기를 시작할 위치 
		//		length	: 복사 길이
		
		
		// 원본 배열의 0 index에서부터 원본 배열의 길이 만큼 복사 후, 복사 배열 3 index서부터 붙여넣기 
		System.arraycopy(originArr, 0, copyArr, 3, originArr.length); //5 
				
		System.out.println();
		
		System.out.println("originArr : " + originArr );
		System.out.println(Arrays.toString(originArr));
		System.out.println("copyArr : " + copyArr);
		System.out.println(Arrays.toString(copyArr));
	}
	
	public void method4() {
		int[] originArr = {1, 2, 3, 4, 5};
		int[] copyArr = new int[10];
		
		System.out.println("originArr : " + originArr );
		System.out.println(Arrays.toString(originArr));
		System.out.println("copyArr : " + copyArr);
		System.out.println(Arrays.toString(copyArr));
		
		// Array.copyOf()를 이용한 깊은 복사
		copyArr = Arrays.copyOf(originArr, originArr.length);//얕은 복사
		
		System.out.println();
		
		System.out.println("originArr : " + originArr );
		System.out.println(Arrays.toString(originArr));
		System.out.println("copyArr : " + copyArr);
		System.out.println(Arrays.toString(copyArr));
	}
}
