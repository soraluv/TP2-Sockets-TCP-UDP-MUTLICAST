package Exercice5;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Random;

public class Sender {
    public static void main(String[] args) {
        String[] proverbes = {
            "Proverbe1",
            "proverbe2",
            "proverbe3",
            "proverbe4"
        };

        Random random = new Random();
        String proverbe = proverbes[random.nextInt(proverbes.length)];

        String hostname = "localhost"; 
        int port = 7676;

        try {
            DatagramSocket socket = new DatagramSocket();
            byte[] buffer = proverbe.getBytes();

            InetAddress address = InetAddress.getByName(hostname);
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length, address, port);

            socket.send(packet);
            System.out.println("Proverbe envoyé : " + proverbe);
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}