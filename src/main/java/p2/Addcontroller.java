package p2;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Addcontroller extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public Addcontroller() {
        
    }
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		RequestDispatcher rd = request.getRequestDispatcher("add.jsp");
		try {
			AddDTO ob1 = new AddDTO();
			ob1.setNum1(Integer.parseInt(request.getParameter("a1")));
			ob1.setNum2(Integer.parseInt(request.getParameter("a2")));
			AddBO ob2 = new AddBO();
			ob2.getAdd(ob1);
			request.setAttribute("a1", ob1);
			rd.forward(request, response);//goes to the jsp
		}
		catch(Exception e) {
			request.setAttribute("error", e.getMessage());
			rd.forward(request, response);
		}
	}

}
