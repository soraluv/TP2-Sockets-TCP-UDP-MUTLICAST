package Exercice7;

import java.net.*;
import java.io.*;
import java.util.Scanner;

public class ClientChat {

    private String pseudo;
    private InetAddress group;
    private int port;
    private MulticastSocket socket;

    public ClientChat(String pseudo, String groupAddress, int port) throws IOException {
        this.pseudo = pseudo;
        this.group = InetAddress.getByName(groupAddress);
        this.port = port;
        this.socket = new MulticastSocket(port);
        socket.joinGroup(group);
        System.out.println("Vous avez rejoint le chat avec le pseudo : " + pseudo);
    }

    private void startReceiver() {
        Thread receiver = new Thread(() -> {
            byte[] buffer = new byte[1024];
            while (true) {
                try {
                    DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                    socket.receive(packet);
                    String message = new String(packet.getData(), 0, packet.getLength());
                    System.out.println(message);  
                } catch (IOException e) {
                    e.printStackTrace();
                    break;
                }
            }
        });
        receiver.start();
    }

    private void startSender() {
        Thread sender = new Thread(() -> {
            Scanner scanner = new Scanner(System.in);
            while (true) {
                try {
                    String message = scanner.nextLine();
                    String fullMessage = pseudo + " : " + message;
                    byte[] data = fullMessage.getBytes();
                    DatagramPacket packet = new DatagramPacket(data, data.length, group, port);
                    socket.send(packet);
                } catch (IOException e) {
                    e.printStackTrace();
                    break;
                }
            }
        });
        sender.start();
    }

    public void start() {
        startReceiver();
        startSender();
    }

    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage : java ClientChat <pseudo>");
            return;
        }
        String pseudo = args[0];
        String groupAddress = "224.0.0.1";
        int port = 8686;

        try {
            ClientChat client = new ClientChat(pseudo, groupAddress, port);
            client.start();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}