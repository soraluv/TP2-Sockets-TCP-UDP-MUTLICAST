package Exercice1;

import java.net.*;
import java.util.*;

public class ServeurThreads {

    public static void main(String[] args) {

        List<String> proverbes = Arrays.asList(
                "Proverbe 1",
                "Proverbe 2",
                "Proverbe 3"
        );

        try {

            ServerSocket server = new ServerSocket(5000);
            System.out.println("Serveur démarré:");

            while (true) {

                Socket client = server.accept();

                ClientHandler thread = new ClientHandler(client, proverbes);
                thread.start();

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}