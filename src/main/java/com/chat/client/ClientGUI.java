package com.chat.client;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientGUI {

    // GUI Components
    private JFrame mainFrame;
    private JTextArea messageArea;
    private JTextField messageInput;
    private JButton sendButton;

    // Networking
    private Socket clientSocket;
    private BufferedReader messageReader;
    private PrintWriter messageWriter;

    // Server details
    private String serverAddress;
    private int serverPort;

    public ClientGUI(String serverAddress, int serverPort) {

        this.serverAddress = serverAddress;
        this.serverPort = serverPort;

        createGUI();
        connectWithServer();
    }

    // Create all GUI components
    private void createGUI() {

        mainFrame = new JFrame("Java Chat Application");

        mainFrame.setSize(500, 600);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setLayout(new BorderLayout());

        // Area where messages appear
        messageArea = new JTextArea();
        messageArea.setEditable(false);
        messageArea.setLineWrap(true);

        JScrollPane scrollPane = new JScrollPane(messageArea);

        // Input field
        messageInput = new JTextField();

        // Send button
        sendButton = new JButton("Send");

        // Bottom panel
        JPanel bottomPanel = new JPanel(new BorderLayout());

        bottomPanel.add(messageInput, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        // Add components to frame
        mainFrame.add(scrollPane, BorderLayout.CENTER);
        mainFrame.add(bottomPanel, BorderLayout.SOUTH);

        mainFrame.setVisible(true);

        // Send message when Enter key is pressed
        messageInput.addActionListener(e -> sendMessage());

        // Send message when button clicked
        sendButton.addActionListener(e -> sendMessage());
    }

    // Connect client with chat server
    private void connectWithServer() {

        try {

            messageArea.append("Connecting to server...\n");

            clientSocket = new Socket(serverAddress, serverPort);

            messageReader = new BufferedReader(
                    new InputStreamReader(clientSocket.getInputStream()));

            messageWriter = new PrintWriter(
                    clientSocket.getOutputStream(), true);

            messageArea.append("Connected successfully!\n");

            // Start listening for incoming messages
            startMessageReceiver();

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    mainFrame,
                    "Unable to connect to server.",
                    "Connection Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Thread for receiving messages
    private void startMessageReceiver() {

        Thread receiveThread = new Thread(() -> {

            try {

                String receivedMessage;

                while ((receivedMessage = messageReader.readLine()) != null) {

                    messageArea.append(receivedMessage + "\n");
                }

            } catch (IOException e) {

                messageArea.append("Server disconnected.\n");

            } finally {

                closeConnection();
            }
        });

        receiveThread.start();
    }

    // Send message to server
    private boolean usernameSent = false;

    private void sendMessage() {

        String userMessage =
                messageInput.getText().trim();

        if (!userMessage.isEmpty()) {

            // Send to server
            messageWriter.println(userMessage);

            // Show own messages only after username
            if (usernameSent) {

                messageArea.append(
                        "You: " + userMessage + "\n");

            } else {

                usernameSent = true;
            }

            // Clear input field
            messageInput.setText("");
        }
    }

    // Close socket and streams
    private void closeConnection() {

        try {

            if (messageReader != null) {
                messageReader.close();
            }

            if (messageWriter != null) {
                messageWriter.close();
            }

            if (clientSocket != null && !clientSocket.isClosed()) {
                clientSocket.close();
            }

        } catch (IOException e) {

            messageArea.append("Error while closing connection.\n");
        }
    }

    // Main method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new ClientGUI("localhost", 12345);

        });
    }
}