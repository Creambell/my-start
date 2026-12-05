package com.kh.example.chap03_Date.Controller;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class DateController {
	public void method() {
		Date today = new Date();
		System.out.println(today);
		
			
		System.out.println(today.getTime()); // 1712628629969
		// Tue Apr 09 11:10:29 KST 2024
			
		Date time = new Date(1712628629969L);
		System.out.println(time);
			
		Date date = new Date(2024, 9, 2);
		System.out.println(date);
	}
	public void method2() {
		// Calendar c = new Calendar();
		Calendar c = Calendar.getInstance();
		System.out.println(c);
		int year = c.get(Calendar.YEAR);
		System.out.println(year);
		int month = c.get(Calendar.MONTH)+1;
		System.out.println(month);
		int date = c.get(Calendar.DATE);
		System.out.println(date);
		int amPm = c.get(Calendar.AM_PM);
		System.out.println(amPm == 0 ? "오전" : "오후");
		int hour = c.get(Calendar.HOUR);
		System.out.println(hour);
		int hour24 = c.get(Calendar.HOUR_OF_DAY);
		System.out.println(hour24);
		int min = c.get(Calendar.MINUTE);
		System.out.println(min);
		int sec = c.get(Calendar.SECOND);
		System.out.println(sec);
		int millisec = c.get(Calendar.MILLISECOND);
		System.out.println(millisec);
		int day = c.get(Calendar.DAY_OF_WEEK);
		System.out.println(day);
		// 일 월 화 수 목 금 토
		// 1 2  3 4  5 6 7
		
		System.out.printf("%d년 %d월 %d일 %d시 %d분 %d초\n", year, month, date, hour, min,sec);
	}
	
	public void method3() {
		int year = 2024;
		int month = 8;
		int date = 2;
		int hour = 17;
		int min = 50;
		int sec = 0;
		GregorianCalendar gc = new GregorianCalendar(year, month, date, hour, min,sec);
		System.out.println(gc);
		
		// 1. Date의 default 출력형식 사용하기
		long time = gc.getTimeInMillis();
		Date endDay = new Date(time);
		System.out.println(endDay);
		
		
		// 2. GregorianCalendar.get() 이용하여 직접 형식 작성하기(생략)
		
		
		// 3. (Date 객체가 있다는 전제하)SimpleDateFormat을 이용하여 형식 작성하기
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd E요일 a hh시 mm분 ss초");
		String end = sdf.format(endDay);
		System.out.println(end);
		
		
		
		
		
		
	}
}
