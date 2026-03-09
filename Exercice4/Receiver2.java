package Exercice4;

import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class Receiver2 {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage : java Receiver <port>");
            return;
        }

        int port = Integer.parseInt(args[0]);
        try {
            DatagramSocket socket = new DatagramSocket(port);
            System.out.println("Receiver en écoute sur le port " + port);

            byte[] buffer = new byte[1024];
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

            socket.receive(packet);
            String message = new String(packet.getData(), 0, packet.getLength());
            System.out.println("Message reçu: " + message);

            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
