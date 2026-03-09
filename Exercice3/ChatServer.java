package Exercice3;

import java.net.*;
import java.io.*;
import java.util.*;

public class ChatServer {

    private static final int PORT = 1234;
    private static Set<ClientHandler> clients = new HashSet<>();

    public static void main(String[] args) throws Exception {

        ServerSocket serverSocket = new ServerSocket(PORT);
        System.out.println("  Serveur de chat démarré...");

        while (true) {

            Socket socket = serverSocket.accept();
            System.out.println(" Un nouveau client est connecté");

            ClientHandler client = new ClientHandler(socket, clients);
            clients.add(client);

            Thread t = new Thread(client);
            t.start();
        }
    }

    public static void broadcast(String message, ClientHandler sender) {
        for (ClientHandler client : clients) {
            if (client != sender) {
                client.sendMessage(message);
            }
        }
    }
}