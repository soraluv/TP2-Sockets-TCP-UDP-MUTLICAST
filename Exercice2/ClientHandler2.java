package Exercice2;

import java.io.*;
import java.net.*;

public class ClientHandler2 extends Thread {

    private Socket socket;

    public ClientHandler2(Socket socket){
        this.socket = socket;
    }

    public void run(){
        try{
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

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}