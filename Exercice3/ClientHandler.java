package Exercice3;

import java.net.*;
import java.io.*;
import java.util.*;

public class ClientHandler implements Runnable {

    private Socket socket;
    private Set<ClientHandler> clients;
    private BufferedReader in;
    private PrintWriter out;
    private String pseudo;

    public ClientHandler(Socket socket, Set<ClientHandler> clients) {
        this.socket = socket;
        this.clients = clients;
    }

    public void run() {

        try {

            in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            out = new PrintWriter(
                    socket.getOutputStream(), true);

            pseudo = in.readLine();

            ChatServer.broadcast(pseudo + " a rejoint le chat", this);

            String message;

            while ((message = in.readLine()) != null) {
                ChatServer.broadcast(pseudo + " : " + message, this);
            }

        } catch (Exception e) {
            System.out.println("Client déconnecté");
        }
    }

    public void sendMessage(String message) {
        out.println(message);
    }
}