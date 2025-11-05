import java.io.*;
import java.net.*;
import java.util.*;

public class AuthServer {
    private static final int PORT = 5000;

    // Simulated database of users
    private static Map<String, String> userDatabase = new HashMap<>();

    public static void main(String[] args) {
        // Add some sample users
        userDatabase.put("admin", "1234");
        userDatabase.put("user1", "pass1");
        userDatabase.put("shrut", "java123");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server started on port " + PORT);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("New client connected.");

                // Handle each client in a separate thread
                new ClientHandler(clientSocket).start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Thread class to handle client
    private static class ClientHandler extends Thread {
        private Socket socket;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        public void run() {
            try (
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            ) {
                out.println("Enter username:");
                String username = in.readLine();

                out.println("Enter password:");
                String password = in.readLine();

                // Authentication logic
                if (userDatabase.containsKey(username) && userDatabase.get(username).equals(password)) {
                    out.println("Login Successful! Welcome, " + username);
                    System.out.println("User '" + username + "' logged in successfully.");
                } else {
                    out.println("Login Failed! Invalid username or password.");
                    System.out.println("Failed login attempt for user: " + username);
                }

            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                try {
                    socket.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}

