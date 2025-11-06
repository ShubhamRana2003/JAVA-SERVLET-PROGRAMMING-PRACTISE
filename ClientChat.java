// ClientChat.java

import java.io.*;
import java.net.*;

public class ClientChat {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 12345)) {

            // Create reader and writer for communication
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));

            String serverMsg, clientMsg;

            // Read welcome message from server
            System.out.println("Server: " + in.readLine());

            while (true) {
                // Client types a message
                System.out.print("Client: ");
                clientMsg = userInput.readLine();
                out.write(clientMsg + "\n");
                out.flush();

                if (clientMsg.equalsIgnoreCase("bye")) {
                    System.out.println("You ended the chat.");
                    break;
                }

                // Read server response
                serverMsg = in.readLine();
                if (serverMsg == null || serverMsg.equalsIgnoreCase("bye")) {
                    System.out.println("Server ended the chat.");
                    break;
                }
                System.out.println("Server: " + serverMsg);
            }

        } catch (IOException e) {
            System.out.println("Client error: " + e.getMessage());
        }
    }
}
