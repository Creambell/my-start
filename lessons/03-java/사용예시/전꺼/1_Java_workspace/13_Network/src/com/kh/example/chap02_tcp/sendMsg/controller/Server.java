package com.kh.example.chap02_tcp.sendMsg.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
	public void startServer() {
		// 1. 서버의 포트번호 지정 : 0~65535 사이 (1023이하는 사용 지양)
		int port = 9500;
		
		try {
			// 2. 서버용 소켓 객체 생성
			ServerSocket server = new ServerSocket(port);
			
			// 3. 클라이언트 쪽에서 접속 요청이 오기를 기다림
			System.out.println("클라이언트의 요청을 기다리고 있습니다....");
			
			// 4. 접속 요청이 오면 요청 수락(accept()) 후 해당 클라이언트에 대한 소켓 객체
			Socket client = server.accept();
			String clientIP = client.getInetAddress().getHostAddress();
			System.out.println(clientIP + "가 연결을 요청함");
			
			// 5. 연결된 클라이언트의 입출력 스트림 생성
			InputStream in = client.getInputStream();
			OutputStream out = client.getOutputStream();
			
			// 6. 보조스트림을 통해 성능 개선
			BufferedReader br = new BufferedReader(new InputStreamReader(in));
			PrintWriter pw = new PrintWriter(out);
			
			
			// 7. 스트림을 통해 읽고 쓰기
			String message = br.readLine(); // 클라이언트 -> 서버 보낸 메세지를 읽어들임
			System.out.println(clientIP + "가 보낸 메세지 : " + message);
			
			pw.println("만나서 반갑습니다."); // 서버 -> 클라이언트 메세지 전송
			pw.flush();
			
			// 8. 통신 종료
			pw.close();
			br.close();
			server.close();
			
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
