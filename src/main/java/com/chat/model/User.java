package com.chat.model;

import java.io.Serializable;

public class User implements Serializable {

    // Username of chat user
    private String username;

    // IP address of connected client
    private String ipAddress;

    // Constructor
    public User(String username, String ipAddress) {

        this.username = username;
        this.ipAddress = ipAddress;
    }

    // Return username
    public String getUsername() {
        return username;
    }

    // Update username
    public void setUsername(String username) {
        this.username = username;
    }

    // Return IP address
    public String getIpAddress() {
        return ipAddress;
    }

    // Convert object into readable text
    @Override
    public String toString() {

        return username + " (" + ipAddress + ")";
    }
}