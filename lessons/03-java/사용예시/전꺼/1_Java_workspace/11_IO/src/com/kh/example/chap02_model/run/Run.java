package com.kh.example.chap02_model.run;

import com.kh.example.chap02_model.dao.CharDAO;

public class Run {
	public static void main(String[] args) {
		CharDAO cd = new CharDAO();
		cd.fileSave();
	}

}
