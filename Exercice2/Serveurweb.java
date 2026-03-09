package Exercice2;

import java.io.*;
import java.net.*;

public class Serveurweb {
    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(8000); 
            System.out.println(" Le serveur lancé sur le port 8000:");

            while(true){
                Socket socket = server.accept(); 
                System.out.println("Client connecté");

                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

               
                String corps = "<HTML><TITLE>Mon serveur</TITLE>" +
                        " Cette page a été envoyée par mon <B>Serveur</B>" +
                        "</HTML>";

                
                out.println("HTTP/1.0 200 OK");
                out.println();
                out.println(corps);

                socket.close();
            }

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}
