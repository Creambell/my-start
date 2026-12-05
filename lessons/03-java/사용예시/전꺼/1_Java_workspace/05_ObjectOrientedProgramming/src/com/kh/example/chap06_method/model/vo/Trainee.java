package com.kh.example.chap06_method.model.vo;

public class Trainee {
	private String name;
	private final String ACADEMY = "KH";
	private char classRoom;
	private String time;
	private static double score; 
	
	public Trainee() {}
	public Trainee(String name, char classRoom, String time, double score) {
		this.name = name;
		this.classRoom = classRoom;
		this.time = time;
		Trainee.score = score;
	}
	
	// 데이터 일부 수정, 데이터 일부 반환(추출)
	public void setName(String name) {
		this.name = name;
	}
	public String getName() {
		return name;
	}
	
	public String getACADEMY() {
		return ACADEMY;
	}
	
	public void setClassRoom(char classRoom) {
		this.classRoom = classRoom;
	}
	public char getClassRoom() {
		return classRoom;
	}
	
	
	public void setTime(String time) {
		this.time = time;
	}
	
	public String getTime() {
		return time;
	}
	
	public static void setScore(double score) {
		Trainee.score = score;
	}
	
	public static double getScore() {
		return score;
	}
	
	
	
	
	public String inform() {
		return ACADEMY + " " + name + " 훈련생은 " + classRoom + "반 " + time + "이고, " + score + "점입니다";
	}
}
