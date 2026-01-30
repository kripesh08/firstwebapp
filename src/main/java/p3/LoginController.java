package p3;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpSession;

import p2.StudentDAO;

//@WebServlet("/LoginController")
public class LoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;
     
    public LoginController() {
       
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		RequestDispatcher rd;
		try {
			LoginDTO od = new LoginDTO();
			od.setUname(request.getParameter("uname"));
			od.setPswd(request.getParameter("pswd"));
			
			LoginDAO dao = new LoginDAO();
			
			if(!dao.checklogin(od)) {
				throw new Exception("Invalid Login details");
			}
			rd = request.getRequestDispatcher("home.jsp");
			HttpSession hs = request.getSession();
			hs.setAttribute("uname", od.getUname());
			
			request.setAttribute("list1", new StudentDAO().getAllStudents());
			
			rd.forward(request, response);
		}
		catch(Exception e) {
			rd = request.getRequestDispatcher("login.jsp");
			request.setAttribute("msg", e.getMessage());
			rd.forward(request, response);
		}
	}

}
