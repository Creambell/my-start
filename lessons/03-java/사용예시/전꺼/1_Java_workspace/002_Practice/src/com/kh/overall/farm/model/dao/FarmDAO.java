package com.kh.overall.farm.model.dao;

import java.util.ArrayList;
import java.util.HashMap;

import com.kh.overall.farm.model.vo.Farm;
import com.kh.overall.farm.model.vo.Purchase;

public class FarmDAO {
	// 농장 정보 삽입
    public void insertFarm(HashMap<String, Farm> farm) {
        // 농장 정보를 삽입하는 메서드
    }

    // 모든 농장 정보 조회
    public HashMap<String, Farm> selectAll() {
        // 모든 농장 정보를 조회하는 메서드
        return null;
    }

    // 구매된 농장 정보 삽입
    public void insertBuyFarm(ArrayList<Purchase> pList) {
        // 구매된 농장 정보를 삽입하는 메서드
    }

    // 모든 구매 정보 조회
    public ArrayList<Purchase> selectAllBuying() {
        // 모든 구매 정보를 조회하는 메서드
        return null;
    }
}
