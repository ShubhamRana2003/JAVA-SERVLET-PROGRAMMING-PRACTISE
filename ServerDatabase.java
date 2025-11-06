// ServerChatDB.java

import java.io.*;
import java.net.*;
import java.sql.*;

public class ServerDatabase {
    private ServerSocket serverSocket;
    private Connection dbConnection;

    public ServerDatabase(int port) throws IOException, SQLException {
        serverSocket = new ServerSocket(port);
        connectToDatabase();
    }

    private void connectToDatabase() throws SQLException {
        // Update path if needed
        String url = "jdbc:sqlite:employee.db";
        dbConnection = DriverManager.getConnection(url);
        System.out.println("Connected to DB.");
    }

    public void start() {
        try (Socket socket = serverSocket.accept()) {
            System.out.println("Client connected!");

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

            String input;
            while ((input = in.readLine()) != null) {
                if (input.equalsIgnoreCase("bye")) break;

                String result = findEmployee(input);
                out.write(result + "\n");
                out.flush();
            }

        } catch (IOException | SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                dbConnection.close();
                serverSocket.close();
            } catch (Exception e) {
                System.out.println("Cleanup error: " + e.getMessage());
            }
        }
    }

    private String findEmployee(String input) throws SQLException {
        String sql;
        boolean isNumeric = input.matches("\\d+");
        if (isNumeric) {
            sql = "SELECT * FROM employees WHERE id = ?";
        } else {
            sql = "SELECT * FROM employees WHERE name = ?";
        }

        try (PreparedStatement stmt = dbConnection.prepareStatement(sql)) {
            if (isNumeric) {
                stmt.setInt(1, Integer.parseInt(input));
            } else {
                stmt.setString(1, input);
            }

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return "Employee: ID=" + rs.getInt("id") +
                       ", Name=" + rs.getString("name") +
                       ", Position=" + rs.getString("position") +
                       ", Salary=" + rs.getDouble("salary");
            } else {
                return "No employee found.";
            }
        }
    }

    public static void main(String[] args) {
        try {
            ServerDatabase server = new ServerDatabase(12345);
            server.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
