package p3;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

//@WebServlet("/hservlet")
public class hservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public hservlet() {
        
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			Map<String,String> m1 = new HashMap<>();
			m1.put("1","https://www.google.com");
			m1.put("2","https://www.mphasis.com");
			m1.put("3","https://www.amazon.com");
			m1.put("4","https://www.microsoft.com");
			response.sendRedirect(m1.get(request.getParameter("h1")));
		}
		catch(Exception e) {
			
		}
	}

}
