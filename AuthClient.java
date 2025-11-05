import java.io.*;
import java.net.*;

public class AuthClient {
    public static void main(String[] args) {
        String serverAddress = "localhost";
        int port = 5000;

        try (
            Socket socket = new Socket(serverAddress, port);
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader userInput = new BufferedReader(
                    new InputStreamReader(System.in));
        ) {
            String fromServer;

            // Read from server and respond accordingly
            while ((fromServer = in.readLine()) != null) {
                System.out.println("Server: " + fromServer);

                if (fromServer.toLowerCase().contains("enter")) {
                    String response = userInput.readLine();
                    out.println(response);
                }

                if (fromServer.toLowerCase().contains("login")) {
                    break; // stop after login message
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
