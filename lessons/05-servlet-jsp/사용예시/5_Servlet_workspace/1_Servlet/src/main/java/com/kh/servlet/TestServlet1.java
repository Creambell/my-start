package com.kh.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class TestServlet1 extends HttpServlet {
	
	@Override // 					요청받기 				응답해주기
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String name = request.getParameter("name"); // name안의 파라미터의 value를 받아오겠다는 뜻
		String gender = request.getParameter("gender");
		String age = request.getParameter("age");
		String foodArr[] = request.getParameterValues("food");
		String city = request.getParameter("city");
		String height = request.getParameter("height");
		
		System.out.println(name);
		System.out.println(gender);
		System.out.println(age);
		System.out.println(Arrays.toString(foodArr));
		System.out.println(city);
		System.out.println(height);
		
		response.setContentType("text/html; charset=UTF-8");
		//응답하기 위한 스트림
		PrintWriter out = response.getWriter();
		out.println("<html>");
		out.println("<head>");
		out.println("<title>개인정보 출력화면</title>");
		out.println("<style>");
		out.println("h2{color: red;}");
		out.println("span{font-weight: bold;}");
		out.println("#name{color: orange;}");
		out.println("#gender{color: yellow; bakcground: black;}");
		out.println("#age{color: green;}");
		out.println("#city{Color: blue;}");
		out.println("#height{Color: navy;}");
		out.println("#food{Color: purple;}");
		out.println("</style>");
		out.println("</head>");
		out.println("<body>");
		out.println("<h2>개인 취향 테스트 결과(GET)</h2>");
		out.println("<span id='name'>" + name + "</span>님은");
		out.println("<span id='age'>" + age + "</span>이시며");
		out.printf("<span id='city'>%s</span>에 사는",city);
		out.printf("키 <span id='height'>%s</span>cm인",height);
		out.printf("<span id='gender'>%s</span>입니다.",gender);
		out.printf("좋아하는 음식은 <span id='food'>;");
		if(foodArr != null) {
			for(int i=0; i<foodArr.length;i++) {
				if(i == 0 ) {
					out.printf("%s", foodArr[i]);
				}else {
					out.printf(",%s", foodArr[i]);
				}
			}
		}else {
			out.print("(없음)");
		}
		out.print("<span>입니다.");
		out.println("</body>");
		out.println("</html>");
		
		
		
		
		
		
		
		
	}
}
