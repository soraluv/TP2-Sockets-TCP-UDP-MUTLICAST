package Exercice2;

import java.io.*;
import java.net.*;

public class Serveurmodif {
    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(8000);
            System.out.println(" Serveur lancé:");

            while(true){
                Socket socket = server.accept();

                BufferedReader file = new BufferedReader(
                new FileReader("C:\\Users\\hp\\OneDrive\\Desktop\\TP2_sys\\Exercice2\\page.html")
);
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

                out.println("HTTP/1.0 200 OK");
                out.println();

                String line;
                while((line = file.readLine()) != null){
                    out.println(line);
                }

                file.close();
                socket.close();
            }

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}