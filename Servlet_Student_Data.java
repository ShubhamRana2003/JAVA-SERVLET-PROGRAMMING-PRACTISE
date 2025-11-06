import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
public class Servlet_Student_Data extends HttpServlet{
	public void doPost(HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException
	{
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		String name = request.getParameter("yourname");
		int Roll_Number = 0;
		Roll_Number = Integer.parseInt(request.getParameter("Roll_Number"));
        String Semester = request.getParameter("Semester");
		out.println("<html>");
		out.println("<head>");
		out.println("<title>STUDENT NAME</title>");
		out.println("</head>");
		out.println("<body>");
		out.println("<h3>Name: "+name+"</h3>");
		out.println("<h3>Roll_Number: "+Roll_Number+"</h3>");
		out.println("<h3>Semester: "+Semester+"</h3>");
		out.println("</body>");
		out.println("</html>");
	}
}