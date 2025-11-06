import java.sql.*;

class TestOracle {
    public static void main(String[] args) {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:xe", "system", "oracle");
            System.out.println("✅ Connected to Oracle!");
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
