package el.controller;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import person.model.vo.Person;


public class ELServlet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		
		String name = request.getParameter("name");
		char gender = request.getParameter("gender").charAt(0);
		int age = Integer.parseInt(request.getParameter("age"));
		
		
		String beverage = request.getParameter("beverage");
		String product[] = request.getParameterValues("product");
		String book = request.getParameter("book");
		String movie = request.getParameter("movie");
		
		Person person = new Person(name,gender,age);
		
		// request scope
		request.setAttribute("p", person); // 변수이름,넣을 값
		request.setAttribute("beverage", beverage);
		request.setAttribute("products", product);
		request.setAttribute("year", 2024);
		
		// session scope
		HttpSession session = request.getSession();
		session.setAttribute("book", book);
		
		// application scope
		ServletContext application = request.getServletContext();
		application.setAttribute("movie",movie);
		
		session.setAttribute("beverage","코카콜라");
		// page->request->session->application 순서로 찾고 찾으면 바로 답을 줍니다.
		application.setAttribute("beverage", "물");
		
		
		// 값을 받고 view로 넘깁니다. 앞서나온 RequsetDispatcher 은 반환값
		RequestDispatcher view = request.getRequestDispatcher("el/01_2_elEnd.jsp");
		view.forward(request,response);
		
		
		
		
		
		
		
		
		
	
	}
}
