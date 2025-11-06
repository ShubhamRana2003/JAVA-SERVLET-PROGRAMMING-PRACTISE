// import java.sql.*;

// public class CreateEmployeeDB {
//     public static void main(String[] args) throws ClassNotFoundException {
//         String url = "jdbc:oracle:thin:@localhost:1521:xe"; // Will create employee.db in your project folder
//         String user = "system";
//         String password = "rana11022003";
//         Connection con = null;

//         String createTableSQL = "CREATE TABLE IF NOT EXISTS employees (" +
//                 "id INTEGER PRIMARY KEY SEQUENCE," +
//                 "name VARCHAR2(200) NOT NULL," +
//                 "position VARCHAR2(200)," +
//                 "salary NUMBER" +
//                 ");";

//         String insertDataSQL = "INSERT INTO employees (name, position, salary) VALUES " +
//                 "('Alice', 'Engineer', 75000.0)," +
//                 "('Bob', 'Manager', 85000.0)," +
//                 "('Charlie', 'Clerk', 45000.0);";

//         try
//         {

//             Class.forName("oracle.jdbc.OracleDriver");
//             con = DriverManager.getConnection(url, user, password);
//             Statement stmt = con.createStatement();
//             stmt.execute(createTableSQL);
//             stmt.executeUpdate(insertDataSQL);

//             System.out.println("Database and table created with sample data.");

//         } catch (SQLException e) {
//             System.out.println("Error: " + e.getMessage());
//         }
//     }
// }
import java.sql.*;

public class CreateEmployeeDB {
    public static void main(String[] args) throws ClassNotFoundException {
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "system";
        String password = "rana11022003";
        Connection con = null;

        // String createTableSQL = "CREATE TABLE employeee (" +
        //         "id NUMBER PRIMARY KEY, " +
        //         "name VARCHAR2(100) NOT NULL, " +
        //         "position VARCHAR2(100), " +
        //         "salary NUMBER" +
        //         ")";

        // String createSequenceSQL = "CREATE SEQUENCE emp_seq START WITH 1 INCREMENT BY 1";

        // String createTriggerSQL = "CREATE OR REPLACE TRIGGER emp_trigger " +
        //         "BEFORE INSERT ON employeee " +
        //         "FOR EACH ROW " +
        //         "BEGIN " +
        //         "SELECT emp_seq.NEXTVAL INTO :new.id FROM dual; " +
        //         "END;";

        String insertDataSQL = "INSERT INTO employeee (id, name, position, salary) VALUES (?, ?, ?, ?)";

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            con = DriverManager.getConnection(url, user, password);
            Statement stmt = con.createStatement();

            // try {
            //     stmt.executeUpdate(createTableSQL);
            //     stmt.executeUpdate(createSequenceSQL);
            //     stmt.executeUpdate(createTriggerSQL);
            //     System.out.println("Table, sequence, and trigger created.");
            // } catch (SQLException e) {
            //     System.out.println("Table or sequence might already exist: " + e.getMessage());
            // }

            PreparedStatement pstmt = con.prepareStatement(insertDataSQL);
            pstmt.setInt(1, 001);
            pstmt.setString(2, "Alice");
            pstmt.setString(3, "Engineer");
            pstmt.setDouble(4, 75000.0);
            pstmt.executeUpdate();

            pstmt.setInt(1, 002);
            pstmt.setString(2, "Bob");
            pstmt.setString(3, "Manager");
            pstmt.setDouble(4, 85000.0);
            pstmt.executeUpdate();

            pstmt.setInt(1, 003);
            pstmt.setString(2, "Charlie");
            pstmt.setString(3, "Clerk");
            pstmt.setDouble(4, 45000.0);
            pstmt.executeUpdate();

            System.out.println("Sample data inserted.");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}