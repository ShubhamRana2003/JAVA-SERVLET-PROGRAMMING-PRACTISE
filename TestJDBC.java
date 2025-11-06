import java.sql.*;

public class TestJDBC {
    public static void main(String[] args) {
        try {
            // Load driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Connect
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/testdb", "root", "password");

            System.out.println("Connection Successful!");

            con.close();
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
