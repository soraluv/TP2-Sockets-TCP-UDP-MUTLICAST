package Exercice6;

import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;

public class MulticastReceiver {
    public static void main(String[] args) {
        int port = 8686;
        String multicastAddress = "224.0.0.1";

        try {

            MulticastSocket socket = new MulticastSocket(port);
            InetAddress group = InetAddress.getByName(multicastAddress);
            socket.joinGroup(group);

            System.out.println("En attente de messages sur " + multicastAddress + ":" + port);

            byte[] buffer = new byte[1024];

            while (true) {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet); 
                String message = new String(packet.getData(), 0, packet.getLength());
                System.out.println("  Message reçu : " + message);
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}