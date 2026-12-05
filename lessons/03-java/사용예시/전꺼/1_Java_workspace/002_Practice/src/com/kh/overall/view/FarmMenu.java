package com.kh.overall.view;

import java.util.Scanner;

import com.kh.overall.farm.controller.FarmController;

public class FarmMenu {
	Scanner sc = Menu.sc;
    FarmController fc = new FarmController();

    public void customerMenu() {
        // 고객 메뉴를 표시하는 메서드
    }

    public void addNewKind() {
        // 새로운 종류를 추가하는 메서드
    }

    public void updateKind() {
        // 종류를 업데이트하는 메서드
    }

    public void removeKind() {
        // 종류를 삭제하는 메서드
    }

    public void printFarm() {
        // 농장 정보를 출력하는 메서드
    }

    public void buyFarm() {
        // 농장에서 물건을 구매하는 메서드
    }

    public void refundFarm() {
        // 물건을 농장으로 환불하는 메서드
    }

    public void printBuyFarm() {
        // 구매된 농장 정보를 출력하는 메서드
    }

    public void printSales() {
        // 매출 정보를 출력하는 메서드
    }
}
