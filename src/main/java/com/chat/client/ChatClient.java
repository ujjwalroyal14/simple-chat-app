package com.chat.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ChatClient {

    // Server details
    private String serverAddress;
    private int serverPort;

    // Networking objects
    private Socket clientSocket;
    private BufferedReader messageReader;
    private PrintWriter messageSender;

    public ChatClient(String serverAddress, int serverPort) {
        this.serverAddress = serverAddress;
        this.serverPort = serverPort;
    }

    // Main method to start client
    public void startClient() {

        try {
            connectToServer();

            // Start thread for receiving messages
            startMessageListener();

            // Send messages from console
            sendMessages();

        } catch (IOException e) {
            System.out.println("Unable to connect to the server.");
            System.out.println("Reason: " + e.getMessage());

        } finally {
            closeEverything();
        }
    }

    // Connect client to server
    private void connectToServer() throws IOException {

        System.out.println("Connecting to server...");

        clientSocket = new Socket(serverAddress, serverPort);

        // Used to receive messages
        messageReader = new BufferedReader( new InputStreamReader(clientSocket.getInputStream()));

        // Used to send messages
        messageSender = new PrintWriter( clientSocket.getOutputStream(), true);

        System.out.println("Connected successfully!");
    }

    // Separate thread to listen for incoming messages
    private void startMessageListener() {

        Thread receiveThread = new Thread(() -> {

            try {
                String incomingMessage;

                // Keep reading messages from server
                while ((incomingMessage = messageReader.readLine()) != null) {
                    System.out.println(incomingMessage);
                }

            } catch (IOException e) {
                System.out.println("Connection lost with server.");

            } finally {
                closeEverything();
            }
        });

        receiveThread.start();
    }

    // Read user input and send messages
    private void sendMessages() {

        Scanner inputScanner = new Scanner(System.in);

        System.out.println("Type your messages below:");
        System.out.println("Type /quit to exit chat.");

        while (true) {

            String userMessage = inputScanner.nextLine();

            // Send message to server
            messageSender.println(userMessage);

            // Exit condition
            if (userMessage.equalsIgnoreCase("/quit")) {
                System.out.println("Leaving chat...");
                break;
            }
        }

        inputScanner.close();
    }

    // Close all resources safely
    private void closeEverything() {

        try {

            if (messageReader != null) {
                messageReader.close();
            }

            if (messageSender != null) {
                messageSender.close();
            }

            if (clientSocket != null && !clientSocket.isClosed()) {
                clientSocket.close();
            }

        } catch (IOException e) {
            System.out.println("Error while closing connection.");
        }
    }

    // Program starts here
    public static void main(String[] args) {

        String host = "localhost";
        int port = 12345;

        ChatClient client = new ChatClient(host, port);

        client.startClient();
    }
}