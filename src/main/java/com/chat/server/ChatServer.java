package com.chat.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ChatServer {

    // Port number where server runs
    private int serverPort;

    // List of connected clients
    private List<ClientHandler> connectedClients;

    // Constructor
    public ChatServer(int serverPort) {

        this.serverPort = serverPort;

        // Thread-safe client list
        connectedClients =
                Collections.synchronizedList(new ArrayList<>());
    }

    // Start chat server
    public void startServer() {

        try (ServerSocket serverSocket =
                     new ServerSocket(serverPort)) {

            System.out.println(
                    "Chat server started on port "
                            + serverPort);

            // Server keeps running forever
            while (true) {

                // Wait for client connection
                Socket clientSocket = serverSocket.accept();

                System.out.println(
                        "New client connected: "
                                + clientSocket
                                .getInetAddress()
                                .getHostAddress());

                // Create handler for client
                ClientHandler clientHandler =
                        new ClientHandler(clientSocket, this);

                // Add client to list
                connectedClients.add(clientHandler);

                // Start client thread
                Thread clientThread =
                        new Thread(clientHandler);

                clientThread.start();
            }

        } catch (IOException e) {

            System.out.println(
                    "Error starting server: "
                            + e.getMessage());
        }
    }

    // Send message to all clients
    public void broadcastMessage(
            String message,
            ClientHandler sender) {

        synchronized (connectedClients) {

            for (ClientHandler client : connectedClients) {

                // Do not send back to sender
                if (client != sender) {

                    client.sendMessage(message);
                }
            }
        }
    }

    // Remove disconnected client
    public void removeClient(ClientHandler client) {

        connectedClients.remove(client);

        System.out.println(
                "Client disconnected: "
                        + client.getClientSocket()
                        .getInetAddress()
                        .getHostAddress());
    }

    // Main method
    public static void main(String[] args) {

        int port = 12345;

        ChatServer server =
                new ChatServer(port);

        server.startServer();
    }
}