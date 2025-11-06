import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
public class Servlet_Student_Info extends HttpServlet{
	public void doGet(HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException
	{
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		out.println("<html>");
		//out.println("<body>");
		out.println("<head>");
		out.println("<title> Hello,Tell me your name!</title>");
		out.println("</head>");
		out.println("<body>");
		out.println("<h1>Student Details</h1><br>");
		out.println("<form action=\"");
		out.println("Servlet_Student_Data\" method=POST>");
		out.println("NAME:<input type=text length=20 name=yourname><br>");
		out.println("Roll Number:<input type=number length=20 name=Roll_Number><br>");
		out.println("Semester:<input type=text length=20 name=Semester><br>");
		out.println("<input type=submit></form>");
		out.println("<input type=reset></form>");
		out.println("</body>");
		out.println("</html>");
	}
}