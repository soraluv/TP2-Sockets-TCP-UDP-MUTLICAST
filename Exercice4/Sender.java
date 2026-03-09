package Exercice4;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Sender {
    public static void main(String[] args) {
        try {
            DatagramSocket socket = new DatagramSocket();
            InetAddress receiverAddress = InetAddress.getByName("localhost"); 
            int port = 7676; 

            String message = "bonjour tout le monde";
            byte[] buffer = message.getBytes();

            DatagramPacket packet = new DatagramPacket(buffer, buffer.length, receiverAddress, port);
            socket.send(packet);

            System.out.println("Message envoyé !");
            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}