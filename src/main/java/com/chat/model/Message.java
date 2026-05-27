package com.chat.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Message implements Serializable {

    // Name of the sender
    private String sender;

    // Actual message text
    private String content;

    // Time when message was created
    private LocalDateTime timestamp;

    // Constructor
    public Message(String sender, String content) {

        this.sender = sender;
        this.content = content;

        // Store current date and time
        this.timestamp = LocalDateTime.now();
    }

    // Return sender name
    public String getSender() {
        return sender;
    }

    // Return message content
    public String getContent() {
        return content;
    }

    // Return timestamp
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    // Convert object into readable string
    @Override
    public String toString() {

        return "[" + timestamp + "] "
                + sender + " : "
                + content;
    }
}