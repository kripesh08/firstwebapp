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
//@WebServlet("/Addtwonumbers")
public class Addtwonumbers extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Addtwonumbers() {
        
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		try{
			out.print("<html><body><h1>Addition of 2 numbers</h1><form action='Addtwonumbers' method='post'>");
			out.print("<br>Enter number 1<input type = 'text' name = 'num1' value='0'/>");
			out.print("<br>Enter number 2<input type = 'text' name = 'num2' value='0'/>");
			out.print("<br>Add<input type = 'radio' name = 'a1' value = '0'");
			out.print("<br>Subtract<input type = 'radio' name = 'a1' value = '1'");
			out.print("<br>Multiply<input type = 'radio' name = 'a1' value = '2'");
			out.print("<br>Divide<input type = 'radio' name = 'a1' value = '3'");
			out.print("<br>");
			out.print("<br>Result<input type = 'text' name = 'result' value='0'/>");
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
			int n2=Integer.parseInt(request.getParameter("num2"));
			int ch=Integer.parseInt(request.getParameter("a1"));
			String ms = "";
			int result = 0;
			
			if(ch == 0) {
				ms="Addition";
				result = n1+n2;
			}
			if(ch == 1) {
				ms="Subtraction";
				result = n1-n2;
			}
			if(ch == 3) {
				ms="Division";
				result = n1/n2;
			}
			if(ch == 2) {
				ms="Multiplication";
				result = n1*n2;
			}
			
			out.print("<html><body><h1>Addition of 2 numbers</h1><form action='Addtwonumbers' method='post'>");
			out.print("<br>Enter number 1<input type = 'text' name = 'num1' value='"+n1+"'/>");
			out.print("<br>Enter number 2<input type = 'text' name = 'num2' value='"+n2+"'/>");
			out.print("<br>Add<input type = 'radio' name = 'a1' value = '0'");
			out.print("<br>Subtract<input type = 'radio' name = 'a1' value = '1'");
			out.print("<br>Multiply<input type = 'radio' name = 'a1' value = '2'");
			out.print("<br>Divide<input type = 'radio' name = 'a1' value = '3'");
			out.print("<br>");
			out.print("<br>"+ms+"<input type = 'text' name = 'result' value='"+result+"'/>");
			out.print("<br><input type = 'submit' value='submit'/></form></body></html>");
		}
		catch(Exception e) {
		
			out.print("<html><body>"+e.getMessage()+"<form action='Addtwonumbers' method='get'>");
			out.print("<br><input type = 'submit' value='back'/></form></body></html>");
		}
	}

}
