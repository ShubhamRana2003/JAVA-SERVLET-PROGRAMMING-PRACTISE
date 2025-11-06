import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class ProductServlet extends HttpServlet {
    public void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws IOException, ServletException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String[] selectedProducts = request.getParameterValues("product");
        int total = 0;

        out.println("<html><body>");
        out.println("<h2>Selected Products</h2>");

        if (selectedProducts != null) {
            out.println("<ul>");
            for (String item : selectedProducts) {
                String[] parts = item.split("-");  // Format: Name-Price
                String name = parts[0];
                int price = Integer.parseInt(parts[1]);
                total += price;

                out.println("<li>" + name + " - Rs" + price + "</li>");
            }
            out.println("</ul>");
            out.println("<h3>Total Price: Rs" + total + "</h3>");
        } else {
            out.println("<p>No items selected.</p>");
        }

        out.println("</body></html>");
    }
}
