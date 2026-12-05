package com.kh.example.chap03_assist.part02_object.model.dao;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

import com.kh.example.chap03_assist.part02_object.moder.vo.Member;

public class ObjectDAO {
	public void fileSave() { // 객체를 데이터로 옮긴 것
		Member[] mArr = {new Member("user01", "pass01", "강건강", "example@example.invalid", 25, '남', 1340.4),
						 new Member("user02", "pass02", "남나눔", "example@example.invalid", 17, '여', 3142.0),
						 new Member("user03", "pass03", "도대남", "example@example.invalid", 30, '남', 1234.5)};
		
		try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("d_object.txt"));) {
			for(int i = 0; i < mArr.length; i++) {
				oos.writeObject(mArr[i]);
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
//	public void fileOpen() {
//		Member[] mArr = new Member[3];
//		
//		
//		try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream("d_object.txt"));) {
//			for(int i = 0; i < mArr.length; i++) {
//				mArr[i]	= (Member)ois.readObject();
//			}
//			
//			for(int i = 0; i < mArr.length; i++) {
//				System.out.println(mArr[i]);
//			}
//			
//		} catch (FileNotFoundException e) {
//			e.printStackTrace();
//		} catch (IOException e) {
//			e.printStackTrace();
//		} catch (ClassNotFoundException e) {
//			e.printStackTrace();
//		}
//	}
	
	public void fileOpen() { // EOFException 은 endofFILE 파일의 끝에 도달하면 나느 에러(사실 에러가 아닌 표시이다)
//		Member[] mArr = new Member[3];
		ArrayList<Member> list = new ArrayList<Member>(); // 크기에 제한이 없음
		
		try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream("d_object.txt"));) {
			while(true) {
				list.add((Member)ois.readObject());
			}	
		} catch(EOFException e	 ) {  // IOEception 앞에 써야함
			System.out.println(list); //
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) { // 이시키가 잡아줌 (부모타입이 자식 객체를 담을수 있기 땜에)
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
	
	public void exampleWrite() {
		// (객체를 먼저 읽어오기)객체 추가해서 파일에 쓰기(무조건 덮어써야 함)
		// 0. 파일에 있는 데이터(객체)를 읽어오기
		// 1. 읽어온 데이터(객체)를 배열에 담기
		// 2. 배열에 새로운 데이터를 추가하기
		// 3. 새 데이터까지 들어간 배열을 파일에 데이터 덮어쓰기
		
		ArrayList<Member> list = new ArrayList<Member>(); // 밖에 써줘야 함
		try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream("d_object.txt"));){
			while(true) {
				Member m = (Member)ois.readObject(); // 0. 파일에 있는 데이터(객체)를 읽어오기
				list.add(m); // 1. 읽어온 데이터(객체)를 배열에 담기
			}
			
		} catch(EOFException e) {
			// 2.배열에 새로운 데이터 추가하기
			list.add(new Member("user04", "pass04", "류라라", "example@example.invalid", 11, '여', 4321.4));
			list.add(new Member("user04", "pass04", "문미미", "example@example.invalid", 33, '여', 5473.1));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} 
		
		// 3. 새 데이터까지 들어간 배열을 파일에 데이터 덮어쓰기
		try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("d_object.txt"));){
			for(int i = 0; i < list.size(); i++) {
				oos.writeObject(list.get(i));
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
