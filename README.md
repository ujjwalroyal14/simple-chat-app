# Simple Chat Application

A multi-threaded chat application built using Core Java, Socket Programming, Multithreading, and Java Swing GUI.

This project follows a client-server architecture where multiple clients can connect to a server and communicate with each other in real time.

---

## Features

- Multi-client chat support
- Server-client communication using Java Sockets
- Separate thread for each connected client
- Console-based chat client
- GUI-based chat client using Swing
- Real-time message broadcasting
- User join/leave notifications
- Simple logging utility
- Object-Oriented Design

---

## Technologies Used

- Java (JDK)
- Socket Programming
- Multithreading
- Java Swing / AWT
- OOP Concepts

---

## Project Structure

```text
src/
├── main/
│   ├── java/
│   │   └── com/
│   │       └── chat/
│   │           ├── client/
│   │           │   ├── ChatClient.java
│   │           │   └── ClientGUI.java
│   │           │
│   │           ├── server/
│   │           │   ├── ChatServer.java
│   │           │   └── ClientHandler.java
│   │           │
│   │           ├── model/
│   │           │   ├── Message.java
│   │           │   └── User.java
│   │           │
│   │           └── util/
│   │               └── Logger.java
│   │
│   └── resources/
│
└── test/
```

---

## Main Components

### ChatServer.java
- Starts the server
- Accepts client connections
- Manages connected clients
- Broadcasts messages

### ClientHandler.java
- Handles communication with one client
- Runs in a separate thread
- Receives and sends messages

### ChatClient.java
- Console-based chat client
- Sends and receives messages using terminal

### ClientGUI.java
- GUI-based chat client using Java Swing
- Allows users to send messages through graphical interface

### Message.java
- Model class for chat messages
- Stores sender, message content, and timestamp

### User.java
- Model class for user information

### Logger.java
- Utility class for formatted logging

---

## How To Run

### Step 1: Give permission to build script

```bash
chmod +x build.sh
```

---

### Step 2: Start Server

```bash
./build.sh server
```

Server will start on port:

```text
12345
```

---

### Step 3: Run Console Client

Open a new terminal window:

```bash
./build.sh client-console
```

---

### Step 4: Run GUI Client

Open another terminal window:

```bash
./build.sh client-gui
```

---

## Concepts Used

- Object-Oriented Programming
- Socket Programming
- Multithreading
- GUI Development
- Event Handling
- Client-Server Architecture

---

## Future Improvements

- Private messaging
- Chat rooms
- File sharing
- Message encryption
- Database integration
- User authentication

---

## Author

Ujjwal Kumar  
B.Tech AIML Student  
Haldia Institute of Technology