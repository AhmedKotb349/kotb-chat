package app.kotb;

import javafx.application.Platform;
import javafx.scene.control.TextArea;

import java.io.*;
import java.net.Socket;

public class ClientThread implements Runnable {

    private PrintWriter out;
    private BufferedReader in;
    private TextArea chatArea;

    public ClientThread(TextArea chatArea) {
        this.chatArea = chatArea;
    }

    public void run() {
        try {
            Socket socket = new Socket("localhost", 5000);
            out = new PrintWriter(socket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            String msg;
            while ((msg = in.readLine()) != null) {
                String finalMsg = msg;
                Platform.runLater(() ->
                        chatArea.appendText(finalMsg + "\n"));
            }

        } catch (IOException e) {
            Platform.runLater(() ->
                    chatArea.appendText("Server not running\n"));
        }
    }

    public void send(String msg) {
        if (out != null) out.println(msg);
    }
}
