package p2;

import java.io.IOException;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class StudentController extends HttpServlet {
	private static final long serialVersionUID = 1L;
    public StudentController() {
    
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		RequestDispatcher rd = request.getRequestDispatcher("home.jsp");
		try {
			StudentDAO dao = new StudentDAO();
			List<StudentDTO> studentlist = dao.getAllStudents();
			request.setAttribute("list1", studentlist);
			rd.forward(request, response);
		}
		catch(Exception e){
			request.setAttribute("error", e.getMessage());
			rd.forward(request, response);
		}
	}

}
