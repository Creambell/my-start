package com.kh.example.chap02_tcp.sendMsg.contorller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client {
	public void startClient() {
		try {
			// 0. 서버의 IP주소와 서버가 정한 포트번호를 먼저 알아내기

			int port = 8500;
			String serverIP = InetAddress.getLocalHost().getHostAddress();	
			// 우리는 한개의 컴퓨터에서 서버와 클라이언트를 같이 쓰기 때문에 ip와 포트번호가 같다(보통은 다른게 맞음)

			// 1. 서버의 IP주소와 서버가 정한 포트번호를 매개변수로 하여 클라이언트용 소켓(Socket) 객체 생성
			Socket socket = new Socket(serverIP, port);
			
			if(socket != null) { // 서버와의 연결이 성공했을 때
				// 2. 서버와의 입출력 스트림 오픈
				// 3. 보조스트림을 통해 성능 개선
				BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
				PrintWriter pw = new PrintWriter(socket.getOutputStream());
			
				// 4. 스트림을 통해 읽고 쓰기
				pw.println("반가워요");
				pw.flush();
				
				System.out.println(br.readLine());
				
				// 5. 통신 종료
				pw.close();
				br.close();
				
				socket.close();
				
				
			}	
		} catch (UnknownHostException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}		
	}
}
