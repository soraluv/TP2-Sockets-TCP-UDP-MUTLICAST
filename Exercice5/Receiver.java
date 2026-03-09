package Exercice5;

import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class Receiver {
    public static void main(String[] args) {
        int port = 7676; 
        try {
            DatagramSocket socket = new DatagramSocket(port);
            System.out.println("  Receiver en écoute sur le port " + port);

            byte[] buffer = new byte[1024]; 
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

            while (true) {
                socket.receive(packet); 
                String message = new String(packet.getData(), 0, packet.getLength());
                System.out.println("Message reçu : " + message);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
