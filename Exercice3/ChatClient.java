package Exercice3;

import java.net.*;
import java.io.*;

public class ChatClient {

    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("localhost", 1234);

        BufferedReader clavier =
                new BufferedReader(new InputStreamReader(System.in));

        PrintWriter out =
                new PrintWriter(socket.getOutputStream(), true);

        BufferedReader in =
                new BufferedReader(new InputStreamReader(socket.getInputStream()));

        System.out.print(" Entrez votre pseudo : ");
        String pseudo = clavier.readLine();

        out.println(pseudo);

        new Thread(() -> {
            try {

                String message;

                while ((message = in.readLine()) != null) {
                    System.out.println(message);
                }

            } catch (Exception e) {
            }
        }).start();
        String message;

        while ((message = clavier.readLine()) != null) {
            out.println(message);
        }
    }
}