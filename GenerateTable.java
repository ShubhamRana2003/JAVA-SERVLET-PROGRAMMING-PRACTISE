import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class GenerateTable extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set response content type
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Retrieve form parameters
        int rows = Integer.parseInt(request.getParameter("rows"));
        int cols = Integer.parseInt(request.getParameter("cols"));

        // Start HTML output
        out.println("<html>");
        out.println("<head><title>Generated Table</title></head>");
        out.println("<body>");
        out.println("<h3>Generated Table of size " + rows + " x " + cols + "</h3>");
        out.println("<table border='1' cellpadding='10' cellspacing='0'>");

        // Generate table cells
        for (int i = 0; i < rows; i++) {
            out.println("<tr>");
            for (int j = 0; j < cols; j++) {
                out.println("<td>kiit</td>");
            }
            out.println("</tr>");
        }

        out.println("</table>");
        out.println("</body>");
        out.println("</html>");
    }
}
