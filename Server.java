import java.io.*;
import java.net.*;
import java.util.*;

public class Server {
    private static Vector<ClientHandler> clients = new Vector<>();

    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(1234);
        System.out.println("Server started on port 1234...");

        while (true) {
            Socket clientSocket = serverSocket.accept();
            System.out.println("New client connected");

            ClientHandler clientHandler = new ClientHandler(clientSocket, clients);
            clients.add(clientHandler);
            new Thread(clientHandler).start();
        }
    }
   
}

class ClientHandler implements Runnable {
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private Vector<ClientHandler> clients;

    public ClientHandler(Socket socket, Vector<ClientHandler> clients) throws IOException {
        this.socket = socket;
        this.clients = clients;
        this.in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        this.out = new PrintWriter(socket.getOutputStream(), true);
    }

    public void run() {
        try {
            String message;
            while ((message = in.readLine()) != null) {
                for (ClientHandler client : clients) {
                    if (client != this) {
                        client.out.println("Client says: " + message);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Client disconnected.");
        }
    }
}
