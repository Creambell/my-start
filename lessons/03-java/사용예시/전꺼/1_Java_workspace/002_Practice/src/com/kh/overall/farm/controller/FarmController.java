package com.kh.overall.farm.controller;

import java.util.ArrayList;
import java.util.HashMap;

import com.kh.overall.farm.model.dao.FarmDAO;
import com.kh.overall.farm.model.vo.Farm;
import com.kh.overall.farm.model.vo.Purchase;

public class FarmController {
	 FarmDAO fd = new FarmDAO();
	    HashMap<String, Farm> farm = new HashMap<String, Farm>();

	    // Constructor
	    public FarmController() {
	        // FarmController 생성자
	    }

	    // 농장 정보 출력
	    public HashMap<String, Farm> printFarm() {
	        // 농장 정보를 출력하는 메서드
	        return fd.printFarm();
	    }

	    // 새로운 종류 추가
	    public Farm addNewKind(String name, Farm f) {
	        // 새로운 종류를 추가하는 메서드
	        return fd.insertNewKind(name, f);
	    }

	    // 새로운 종류 삽입
	    public void insertNewKind() {
	        // 새로운 종류를 삽입하는 메서드
	    }

	    // 농장 존재 여부 확인
	    public boolean checkFarm(String name) {
	        // 농장이 존재하는지 확인하는 메서드
	        return fd.checkFarm(name);
	    }

	    // 이름 변경
	    public void changeName(String originName, String newName) {
	        // 이름을 변경하는 메서드
	        fd.changeName(originName, newName);
	    }

	    // 번호 변경
	    public void changeNumber(int menuNum, String name, int newNum) {
	        // 번호를 변경하는 메서드
	        fd.changeNumber(menuNum, name, newNum);
	    }

	    // 농장 제거
	    public void removeFarm(String name) {
	        // 농장을 제거하는 메서드
	        fd.removeFarm(name);
	    }

	    // 농장에서 물건 구매
	    public void buyFarm(String name, int price, int num, int total) {
	        // 농장에서 물건을 구매하는 메서드
	        fd.buyFarm(name, price, num, total);
	    }

	    // 구매된 농장 정보 출력
	    public ArrayList<Purchase> printBuyFarm() {
	        // 구매된 농장 정보를 출력하는 메서드
	        return fd.printBuyFarm();
	    }

	    // 환불
	    public void refund(ArrayList<Purchase> list) {
	        // 환불하는 메서드
	        fd.refund(list);
	    }

	    // 모든 구매 정보 조회
	    public ArrayList<Purchase> selectAllBuying() {
	        // 모든 구매 정보를 조회하는 메서드
	        return fd.selectAllBuying();
	    }
}
