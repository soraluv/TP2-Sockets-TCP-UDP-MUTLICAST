package Exercice4;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;
import java.util.Random;

public class Sender2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez le port du receiver : ");
        int port = scanner.nextInt();
        scanner.nextLine(); 

        String[] proverbes = {
            "Proverbe1",
            "proverbe2",
            "proverbe3",
            "proverbe4"

        };

        Random rand = new Random();
        String message = proverbes[rand.nextInt(proverbes.length)];

        try {
            DatagramSocket socket = new DatagramSocket();
            InetAddress receiverAddress = InetAddress.getByName("localhost");

            byte[] buffer = message.getBytes();
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length, receiverAddress, port);
            socket.send(packet);

            System.out.println("  Proverbe envoyé: " + message);
            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}