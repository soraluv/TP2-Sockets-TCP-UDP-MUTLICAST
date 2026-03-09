package Exercice1;

import java.io.PrintWriter;
import java.net.Socket;
import java.util.List;
import java.util.Random;

public class ClientHandler extends Thread {

    private Socket client;
    private List<String> proverbes;

    public ClientHandler(Socket client, List<String> proverbes) {
        this.client = client;
        this.proverbes = proverbes;
    }

    public void run() {

        try {

            Random random = new Random();
            String proverbe = proverbes.get(random.nextInt(proverbes.size()));

            PrintWriter out = new PrintWriter(client.getOutputStream(), true);
            out.println(proverbe);

            client.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}