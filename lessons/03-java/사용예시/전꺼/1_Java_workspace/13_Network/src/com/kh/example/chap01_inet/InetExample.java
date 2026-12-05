package com.kh.example.chap01_inet;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class InetExample {
	public static void main(String[] args) {
		try {
			InetAddress localIP = InetAddress.getLocalHost();
			System.out.println("localIP : " + localIP);
			System.out.println("내 PC명 : " + localIP.getHostName());
			System.out.println("내 PC명 : " + localIP.getHostAddress());
			
			InetAddress khIP = InetAddress.getByName("www.kh-academy.co.kr");
			System.out.println("KH 서버 명 : " + khIP.getHostName());
			System.out.println("KH 서버 명 : "  + khIP.getHostAddress());
			
			InetAddress[] googleIPs = InetAddress.getAllByName("www.google.com");
			System.out.println("구글 IP 개수 : "  + googleIPs.length);
			InetAddress[] naverIPs = InetAddress.getAllByName("www.naver.com");
			System.out.println("네이버 IP 개수 : "  + naverIPs.length);
			for(int i =0; i < naverIPs.length; i++) {
				System.out.println("네이버 IP : "  + naverIPs[i].getHostAddress());
			}
			
			
			
		} catch (UnknownHostException e) {
			e.printStackTrace();
		}
	}
}
