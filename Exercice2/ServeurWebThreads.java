package Exercice2;

import java.net.*;

public class ServeurWebThreads {

    public static void main(String[] args) {
        try{
            ServerSocket server = new ServerSocket(8000);
            System.out.println("Serveur lancé sur le port 8000:");

            while(true){
                Socket socket = server.accept();
                System.out.println("Client connecté");

                ClientHandler2 client = new ClientHandler2(socket); 
                client.start();
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}