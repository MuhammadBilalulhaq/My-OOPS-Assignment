import java.io.*;
import java.net.*;

public class SingleThreadServer {
    private static final int PORT = 12346;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server is running and waiting for one client...");

            // Accept only one client
            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connected: " + clientSocket);

            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

            // Ask for username
            out.println("Enter your username:");
            String username = in.readLine();
            System.out.println("User " + username + " connected.");
            out.println("Welcome to the chat, " + username + "!");
            out.println("Type 'quit' to exit.");

            // Communication loop
            String inputLine;
            while ((inputLine = in.readLine()) != null) {
                if (inputLine.equalsIgnoreCase("quit")) {
                    out.println("Goodbye, " + username + "!");
                    break;
                }
                System.out.println("[" + username + "]: " + inputLine);
                out.println("Server received: " + inputLine);
            }

            System.out.println("User " + username + " disconnected.");
            in.close();
            out.close();
            clientSocket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
