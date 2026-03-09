package Exercice1;

import java.io.*;
import java.net.*;
import java.util.*;

public class Serveurmodifie {

    public static void main(String[] args) {

        List<String> proverbes = new ArrayList<>();
        
        try {
            BufferedReader reader = new BufferedReader(
            new FileReader("C:\\Users\\hp\\OneDrive\\Desktop\\TP2_sys\\Exercice1\\proverbes.txt"));
            String ligne;

            while ((ligne = reader.readLine()) != null) {
                proverbes.add(ligne);
            }

            reader.close();

            ServerSocket server = new ServerSocket(5000);
            System.out.println("Le serveur est démarré:");

            while (true) {

                Socket client = server.accept();
                System.out.println("le client est  connecté");

                Random random = new Random();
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