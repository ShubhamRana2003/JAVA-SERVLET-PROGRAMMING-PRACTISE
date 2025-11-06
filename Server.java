// ServerChat.java

import java.io.*;
import java.net.*;
import java.sql.*;
public class Server {
    private ServerSocket serverSocket;

    public Server(int port) throws IOException {
        serverSocket = new ServerSocket(port);
    }

    public void start() {
        System.out.println("Server is running. Waiting for a client to connect...");
        try (Socket socket = serverSocket.accept()) {
            System.out.println("Client connected: " + socket.getInetAddress());

            // Create reader and writer for communication
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            BufferedReader serverInput = new BufferedReader(new InputStreamReader(System.in));

            String clientMsg, serverMsg;

            // Initial welcome
            out.write("Welcome to the Server! Type 'bye' to exit.\n");
            out.flush();

            while (true) {
                // Read message from client
                clientMsg = in.readLine();
                if (clientMsg == null || clientMsg.equalsIgnoreCase("bye")) {
                    System.out.println("Client disconnected.");
                    break;
                }
                System.out.println("Client: " + clientMsg);

                // Server types a response
                System.out.print("Server: ");
                serverMsg = serverInput.readLine();
                out.write(serverMsg + "\n");
                out.flush();

                if (serverMsg.equalsIgnoreCase("bye")) {
                    System.out.println("Server ended the chat.");
                    break;
                }
            }

        } catch (IOException e) {
            System.out.println("Error in communication: " + e.getMessage());
        } finally {
            try {
                serverSocket.close();
            } catch (IOException e) {
                System.out.println("Could not close server socket.");
            }
        }
    }
    public void Empdetails(String query)
    {
        String sql = "jdbc:oracle:thin:@localhost:1521:xe";
        String id = "system";
        String password = "rana11022003";
        Connection con = null;
        try
        {
            Class.forName("oracle.jdbc.OracleDriver");
            System.out.println("Connection stablished");
            con = DriverManager.getConnection(sql,id,password);
            PreparedStatement st = con.prepareStatement("Select * from Employees where Employee_Id = ?");
            st.setString(0, query);
            ResultSet rs = st.executeQuery();
            while(rs.next())
            {
                System.out.println("Employee ID: "+rs.getString("Employee_ID"));
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        try {
            Server server = new Server(12345); // Use any free port above 1024
            server.start();
        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
}