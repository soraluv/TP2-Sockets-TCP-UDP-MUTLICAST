package Exercice6;

import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.util.Random;

public class MulticastSender {
    public static void main(String[] args) {
        String[] proverbes = {
            "Proverbe1",
            "proverbe2",
            "proverbe3",
            "proverbe4"
        };

        int port = 8686;
        String multicastAddress = "224.0.0.1";

        try {
            MulticastSocket socket = new MulticastSocket();
            InetAddress group = InetAddress.getByName(multicastAddress);

            Random rand = new Random();
            String proverbe = proverbes[rand.nextInt(proverbes.length)];

            byte[] buffer = proverbe.getBytes();

            DatagramPacket packet = new DatagramPacket(buffer, buffer.length, group, port);
            socket.send(packet); 

            System.out.println("Proverbe envoyé : " + proverbe);

            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}