import java.io.*; 
import javax.servlet.*; 
import javax.servlet.http.*; 

public class AddNumbers extends HttpServlet 
{
    	public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException 
	{
        	response.setContentType("text/html");
        	PrintWriter out = response.getWriter();

        	out.println("<html>");
        	out.println("<head><title>Add Two Numbers</title></head>");
        	out.println("<body>");
        	out.println("<h2>Add Two Numbers</h2>");
        	out.println("<form action = \"");
		out.println("AddNumbersServlet\" method = POST>");
        	out.println("Number 1: <input type='text' name='num1' /><br><br>");
        	out.println("Number 2: <input type='text' name='num2' /><br><br>");
        	out.println("<input type='submit' value='Add' /><br><br>");
        	out.println("Sum: <input type='text' name='sum' readonly />");
        	out.println("</form>");
        	out.println("</body>");
        	out.println("</html>");
    	}

}