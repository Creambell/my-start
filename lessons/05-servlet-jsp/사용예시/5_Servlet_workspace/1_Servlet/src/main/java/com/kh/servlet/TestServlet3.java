package com.kh.servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class TestServlet3 extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("잘 들어오니?");
		request.setCharacterEncoding("UTF-8");
		
		String name = request.getParameter("name");
		String gender = request.getParameter("gender");
		String age = request.getParameter("age");
		String city = request.getParameter("city");
		String height = request.getParameter("height");
		String[] foodArr = request.getParameterValues("food");
		
		// view -> Back : Parameter(name) getParameter()
		// view -> view
		// Back -> view : 속성(attribute) setAttribute()/getAttribute()
		request.setAttribute("name", name);
		request.setAttribute("gender", gender);
		request.setAttribute("age", age);
		request.setAttribute("city", city);
		request.setAttribute("height", height);
		request.setAttribute("foods", foodArr);
		request.setAttribute("year", 2024);
		
		// 기본 경로 : ~~~~/webapp/ 까지가 getRequestDispatcher이 원하는 경로
		RequestDispatcher view = request.getRequestDispatcher("../testServlet3End.jsp");
		view.forward(request, response);
		// 위쪽이 경로설정 / 밑에는 forword로 보내주기입니다.
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}

