package Exercice1;

import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Serveur {

    public static void main(String[] args) {

        List<String> proverbes = Arrays.asList(
                "Proverbe 1",
                "Proverbe 2",
                "Proverbe 3",
                "Proverbe 4"
        );

        try {
            ServerSocket server = new ServerSocket(5000);
            System.out.println(" Le serveur est démarré...");
            Random random = new Random();
            while (true) {

                Socket client = server.accept();
                System.out.println("Le Client est connecté");

                
                String proverbe = proverbes.get(random.nextInt(proverbes.size()));

                PrintWriter out = new PrintWriter(client.getOutputStream(), true);
                out.println(proverbe);

                client.close();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}