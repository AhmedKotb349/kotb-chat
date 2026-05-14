package app.kotb;

import java.io.*;
import java.net.*;
import java.util.*;

public class ServerMain {

    private static final List<PrintWriter> clients = new ArrayList<>();

    public static void main(String[] args) {
        try (ServerSocket server = new ServerSocket(5000)) {
            System.out.println("Server running on port 5000");

            while (true) {
                Socket socket = server.accept();
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                clients.add(out);

                new Thread(() -> handleClient(socket)).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void handleClient(Socket socket) {
        try (BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()))) {

            String msg;
            while ((msg = in.readLine()) != null) {
                broadcast(msg);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void broadcast(String msg) {
        for (PrintWriter client : clients) {
            client.println(msg);
        }
    }
}
