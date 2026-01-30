package p2;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
public class Studentinsertcontroller extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public Studentinsertcontroller() {
        
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			StudentDTO od = new StudentDTO();
			od.setStudentid(Integer.parseInt(request.getParameter("studentid")));
			od.setFirstname(request.getParameter("fname"));
			od.setLastname(request.getParameter("lname"));
			od.setStudentdob(request.getParameter("dob"));
			if("1".equals(request.getParameter("e"))){
				RequestDispatcher rd1 = request.getRequestDispatcher("home.jsp");
				new StudentDAO().updateStudents(od);
				request.setAttribute("list1",new StudentDAO().getAllStudents());
				rd1.forward(request, response);
			}
			else if("2".equals(request.getParameter("d"))) {
				RequestDispatcher rd2 = request.getRequestDispatcher("home.jsp");
				int studentid = Integer.parseInt(request.getParameter("studentid"));
				StudentDAO dao = new StudentDAO();
                dao.deleteStudents(studentid);
				request.setAttribute("list1",new StudentDAO().getAllStudents());
				rd2.forward(request, response);
			}
			else {
				RequestDispatcher rd3 = request.getRequestDispatcher("home.jsp");
				new StudentDAO().insertStudents(od);
				request.setAttribute("list1",new StudentDAO().getAllStudents());
				rd3.forward(request, response);
			}
		}
		catch(Exception e){
			RequestDispatcher rd4 = request.getRequestDispatcher("home.jsp");
			request.setAttribute("msg", e.getMessage());
			rd4.forward(request, response);
		}
	}
}
