package p1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Addtwonumbers
 */
//@WebServlet("/Multiplicationtable")
public class Multiplicationtable extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Multiplicationtable() {
        
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		try{
			out.print("<html><body><h1 style='color:pink' padding='1px'>Multiplication Tables</h1><form action='Multiplicationtable' method='post'>");
			out.print("<br>Enter the number<input type = 'text' name = 'num1' value='0'/>");
			out.print("<br><input type = 'submit' value='submit'/></form></body></html>");
		}
		catch(Exception e) {
			
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		try{
			int n1=Integer.parseInt(request.getParameter("num1"));
			out.print("<html><body><h1 style='color:pink' padding='1px'>Multiplication Tables</h1><form action='Multiplicationtable' method='post'>");
			out.print("<br>Enter the number<input type = 'text' name = 'num1' value='"+n1+"'/>");
			out.print("<br><input type = 'submit' value='submit'/></form><table border='1'>");
			for(int i=1;i<=10;i++) {
				out.print("<tr><td>"+n1+"</td><td>*</td><td>"+i+"</td><td>"+(n1*i)+"</td></tr>");
			}
			out.print("</table></body></html>");
		}
		catch(Exception e) {
		
			out.print("<html><body>"+e.getMessage()+"<form action='Multiplicationtable' method='get'>");
			out.print("<br><input type = 'submit' value='back'/></form></body></html>");
		}
	}

}
