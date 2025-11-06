import java.io.*; 
import javax.servlet.*; 
import javax.servlet.http.*; 

public class AddNumbersServlet extends HttpServlet 
{
    	public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException 
	{
        	response.setContentType("text/html");
        	PrintWriter out = response.getWriter();

        	String num1Str = request.getParameter("num1");
        	String num2Str = request.getParameter("num2");

        	int num1 = 0;
        	int num2 = 0;
        	int sum = 0;
        	boolean validInput = true;

        	try 
		{
            		num1 = Integer.parseInt(num1Str);
            		num2 = Integer.parseInt(num2Str);
            		sum = num1 + num2;
        	} 
		catch (NumberFormatException e) 
		{
            		validInput = false;
        	}

        	out.println("<html>");
        	out.println("<head><title>Add Two Numbers</title></head>");
        	out.println("<body>");
        	out.println("<h2>Add Two Numbers</h2>");
        	out.println("<form action = \"");
			out.println("AddNumbersServlet\" method = POST>");
        	out.println("Number 1: <input type='text' name='num1' value='" + (num1Str != null ? num1Str : "") + "' /><br><br>");
        	out.println("Number 2: <input type='text' name='num2' value='" + (num2Str != null ? num2Str : "") + "' /><br><br>");
        	out.println("<input type='submit' value='Add' /><br><br>");
        	out.println("Sum: <input type='text' name='sum' value='");
        	if (validInput) 
		{
            		out.println(sum);
        	} 
		else 
		{
            		out.println("Invalid input");
        	}
        	out.println("' readonly />");
        	out.println("</form>");
        	out.println("</body>");
        	out.println("</html>");
    	}
}
