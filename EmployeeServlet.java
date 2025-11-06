import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.util.*;
public class EmployeeServlet extends HttpServlet {
    private static Map<String, String[]> employeeDB = new HashMap<>();

    public void doPost(HttpServletRequest request, HttpServletResponse response) 
        throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String empId = request.getParameter("empId");
        String empName = request.getParameter("empName");
        String empDept = request.getParameter("empDept");
        String empSalary = request.getParameter("empSalary");
        String action = request.getParameter("action");

        out.println("<html><body>");
        
        switch(action) {
            case "add":
                employeeDB.put(empId, new String[]{empName, empDept, empSalary});
                out.println("<h3>Employee Added Successfully!</h3>");
                break;

            case "update":
                if(employeeDB.containsKey(empId)) {
                    employeeDB.put(empId, new String[]{empName, empDept, empSalary});
                    out.println("<h3>Employee Updated Successfully!</h3>");
                } else {
                    out.println("<h3>Employee ID not found!</h3>");
                }
                break;

            case "delete":
                if(employeeDB.containsKey(empId)) {
                    employeeDB.remove(empId);
                    out.println("<h3>Employee Deleted Successfully!</h3>");
                } else {
                    out.println("<h3>Employee ID not found!</h3>");
                }
                break;

            default:
                out.println("<h3>Invalid Action</h3>");
        }

        // Display all employees
        out.println("<h2>Current Employees:</h2>");
        out.println("<table border='1'><tr><th>ID</th><th>Name</th><th>Dept</th><th>Salary</th></tr>");
        for(Map.Entry<String, String[]> entry : employeeDB.entrySet()) {
            String[] details = entry.getValue();
            out.println("<tr><td>"+entry.getKey()+"</td><td>"+details[0]+"</td><td>"+details[1]+"</td><td>"+details[2]+"</td></tr>");
        }
        out.println("</table>");

        out.println("</body></html>");
    }
}
