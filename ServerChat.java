// ServerChat.java

import java.io.*;
import java.net.*;

public class ServerChat {
    private ServerSocket serverSocket;

    public ServerChat(int port) throws IOException {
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

    public static void main(String[] args) {
        try {
            ServerChat server = new ServerChat(12345); // Use any free port above 1024
            server.start();
        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
}
