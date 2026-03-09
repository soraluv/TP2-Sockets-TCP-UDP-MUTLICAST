package Exercice3;

import javax.swing.*;
import java.awt.*;
import java.net.*;
import java.io.*;

public class ClientGUI {

    private JTextArea messages;
    private JTextField input;
    private PrintWriter out;

    public ClientGUI() throws Exception {

        Socket socket = new Socket("localhost", 1234);

        BufferedReader in =
                new BufferedReader(new InputStreamReader(socket.getInputStream()));

        out = new PrintWriter(socket.getOutputStream(), true);

        String pseudo = JOptionPane.showInputDialog(" Entrez votre pseudo :");
        out.println(pseudo);

        JFrame frame = new JFrame(" Chat Client");

        messages = new JTextArea(20, 40);
        messages.setEditable(false);

        input = new JTextField();

        frame.add(new JScrollPane(messages), BorderLayout.CENTER);
        frame.add(input, BorderLayout.SOUTH);

        frame.pack();
        frame.setVisible(true);

        input.addActionListener(e -> {
            out.println(input.getText());
            input.setText("");
        });

        new Thread(() -> {
            try {

                String msg;

                while ((msg = in.readLine()) != null) {
                    messages.append(msg + "\n");
                }

            } catch (Exception e) {
            }
        }).start();
    }

    public static void main(String[] args) throws Exception {
        new ClientGUI();
    }
}