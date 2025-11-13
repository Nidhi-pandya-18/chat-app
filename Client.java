import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 1234);
        System.out.println("Connected to chat server");

        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        // Read from server
        Thread readThread = new Thread(() -> {
            String serverMsg;
            try {
                while ((serverMsg = in.readLine()) != null) {
                    System.out.println(serverMsg);
                }
            } catch (IOException e) {
                System.out.println("Disconnected from server");
            }
        });

        // Write to server
        Thread writeThread = new Thread(() -> {
            String userInput;
            try {
                while ((userInput = input.readLine()) != null) {
                    out.println(userInput);
                }
            } catch (IOException e) {
                System.out.println("Connection closed");
            }
        });

        readThread.start();
        writeThread.start();
    }
}
