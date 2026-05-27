package com.chat.server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable {

    // Client socket connection
    private Socket clientSocket;

    // Reference to main server
    private ChatServer chatServer;

    // Used to send messages
    private PrintWriter messageWriter;

    // Used to receive messages
    private BufferedReader messageReader;

    // Name of connected client
    private String clientName;

    // Constructor
    public ClientHandler(
            Socket clientSocket,
            ChatServer chatServer) {

        this.clientSocket = clientSocket;
        this.chatServer = chatServer;
    }

    // Thread execution starts here
    @Override
    public void run() {

        try {

            // Output stream
            messageWriter =
                    new PrintWriter(
                            clientSocket.getOutputStream(),
                            true);

            // Input stream
            messageReader =
                    new BufferedReader(
                            new InputStreamReader(
                                    clientSocket.getInputStream()));

            // Ask client for name
            messageWriter.println(
                    "Welcome to the chat! Enter your name:");

            clientName = messageReader.readLine();

            // Default username
            if (clientName == null
                    || clientName.trim().isEmpty()) {

                clientName = "Anonymous";
            }

            // Notify everyone
            chatServer.broadcastMessage(
                    clientName + " joined the chat.",
                    this);

            String clientMessage;

            // Continuously receive messages
            while ((clientMessage =
                    messageReader.readLine()) != null) {

                // Exit command
                if (clientMessage.equalsIgnoreCase("/quit")) {

                    break;
                }

                // Broadcast message
                chatServer.broadcastMessage(
                        clientName + ": " + clientMessage,
                        this);
            }

        } catch (IOException e) {

            System.out.println(
                    "Error handling client "
                            + clientName
                            + ": "
                            + e.getMessage());

        } finally {

            closeConnection();
        }
    }

    // Send message to client
    public void sendMessage(String message) {

        if (messageWriter != null) {

            messageWriter.println(message);
        }
    }

    // Return socket object
    public Socket getClientSocket() {

        return clientSocket;
    }

    // Close client connection
    private void closeConnection() {

        try {

            // Remove client from server
            chatServer.removeClient(this);

            // Notify others
            chatServer.broadcastMessage(
                    clientName + " left the chat.",
                    this);

            // Close streams and socket
            if (messageReader != null) {
                messageReader.close();
            }

            if (messageWriter != null) {
                messageWriter.close();
            }

            if (clientSocket != null) {
                clientSocket.close();
            }

        } catch (IOException e) {

            System.out.println(
                    "Error closing connection for "
                            + clientName);
        }
    }
}