package employee.controller;

import java.io.IOException;

import employee.model.service.EmployeeService;
import employee.model.vo.Employee;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class LoginServlet
 */
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
[REDACTED: local credential or account setting]
		
		Employee e= new Employee();
		e.setEmpNo(id);
		e.setPwd(pwd);
		
		EmployeeService eService = new EmployeeService();
		Employee loginUser = eService.login(e);
		
		if(loginUser != null) {
			HttpSession session = request.getSession();
			session.setAttribute("loginUser", loginUser);
			session.setMaxInactiveInterval(600); // 10분 제한 걸기
			response.sendRedirect(request.getContextPath());
			// response.sendRedirect("index.jsp");
			// 데이터를 가져와서 session에서 가져왔기때문에 
			// sendRedirect는 res,req를 새로운 객체로 만들기때문에 담을 수 있다.
			// 세션에 데이터가 있기때문에 req가 아무리 새롭게 만들어져도 영향이 없다.
			// 그렇기에 로그인시 url을 변경할 수 있게 해줍니다.
			//.forward(request, response);
		}else {
			request.setAttribute("msg", "로그인을 실패했습니다.");
			request.getRequestDispatcher("WEB-INF/views/common/errorPage.jsp").forward(request, response);
			
		}
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
