package com.kh.example.chap02_tcp.sendMsg.run;

import com.kh.example.chap02_tcp.sendMsg.contorller.Server;

public class SeverRun {
	public static void main(String[] args) {
		new Server().stratSever(); // 항상 서버부터 시작
	}
}
