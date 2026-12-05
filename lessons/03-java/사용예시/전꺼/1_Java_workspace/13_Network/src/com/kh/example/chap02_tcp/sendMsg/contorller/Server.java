package com.kh.example.chap02_tcp.sendMsg.contorller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
	public void stratSever() {
		// 1. 서버의 포트번호 정하기 : 0~65535 사이 (1023이하는 사용 지양)(8천~9천번대를 많이 사용함 1023이하는 다른프로그램이 많이 사용해서 안씀
		int port = 8500;
	
		try {
			// 2. 서버용 소켓 객체(SeverSocket) 생성 후 포트와 결합 // (8500)안에 그냥 8500을 생으로 넣어도 됨 변수만들어서 안해도 되고
			ServerSocket server = new ServerSocket(port); 
			
			// 3. 클라이언트 쪽에서 접속 요청이 오기를 기다림
			System.out.println("클라이언트의 요청을 기다리고 있습니다...");
			
			// 4. 접속 요청이 오면 요청 수락(accpet()) 후 해당 클라이언트에 대한 소켓 객체 생성
			Socket client = server.accept();
			
			String clientIP = client.getInetAddress().getHostAddress();
			System.out.println(clientIP + "가 연결을 요청함...");
			
			// 5. 연결된 클라이언트와 입출력 스트림 생성
			InputStream in = client.getInputStream();
			OutputStream out = client.getOutputStream();
			
			// 6. 보조스트림을 통해 성능 개선(한글 사용해야 하기 때문에 우린 필요하다)
			BufferedReader br = new BufferedReader(new InputStreamReader(in));
			// in아 byte기반이다 Steam으로 끝나서 - byte기반을 한글로 쓰면 무조건 깨심
			// InputSteamReader를 통해 문자기반으로 바꿈 - BufferedReader로 읽음
			PrintWriter pw = new PrintWriter(out);
			
			// 7. 스트림을 통해 읽고 쓰기
			String message = br.readLine(); // 클라이언트->서버 보낸 메세지를 읽어들임
			System.out.println(clientIP + "가 보낸 메세지 : " + message);
			
			pw.println("만나서 반갑습니다"); // 서버->클라이언트 메세지 전송
			pw.flush(); 
			
			// 8. 통신 종료
			pw.close(); // out도 닫힘
			br.close(); // in도 닫힘
			
			server.close();
			
			
			
			
			
			
			
			
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
