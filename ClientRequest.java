// ClientChat.java

import java.io.*;
import java.net.*;

public class ClientRequest {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 12345)) {

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));

            System.out.println("Connected to server!");
            System.out.println("Type employee name or ID (or 'bye' to exit):");

            String query, response;
            while ((query = userInput.readLine()) != null) {
                out.write(query + "\n");
                out.flush();

                if (query.equalsIgnoreCase("bye")) break;

                response = in.readLine(); // Get response from server
                System.out.println("Server: " + response);
            }

        } catch (IOException e) {
            System.out.println("Client error: " + e.getMessage());
        }
    }
}
