import java.io.*;
import java.net.*;
import java.util.Scanner;

public class SingleThreadClient {
    private static final String SERVER_ADDRESS = "localhost";
    private static final int SERVER_PORT = 12346;

    public static void main(String[] args) {
        try (Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Connected to the chat server!");

            // First, read server’s greeting messages
            System.out.println(in.readLine()); // "Enter your username:"
            String username = scanner.nextLine();
            out.println(username);

            System.out.println(in.readLine()); // "Welcome..."
            System.out.println(in.readLine()); // "Type 'quit'..."

            // Chat loop
            String userInput;
            while (true) {
                userInput = scanner.nextLine();
                out.println(userInput);

                if (userInput.equalsIgnoreCase("quit")) {
                    System.out.println(in.readLine()); // Goodbye message
                    break;
                }

                String serverResponse = in.readLine();
                System.out.println(serverResponse);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
