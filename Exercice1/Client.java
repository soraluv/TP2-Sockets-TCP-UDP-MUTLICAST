package Exercice1;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Socket;

public class Client {

    public static void main(String[] args) {

        try {

            Socket socket = new Socket("localhost", 5000);

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            String proverbe = in.readLine();

            System.out.println("Proverbe reçu : " + proverbe);

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}