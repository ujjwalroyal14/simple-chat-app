package com.chat.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {

    // Format for date and time
    private static final DateTimeFormatter timeFormatter =
            DateTimeFormatter.ofPattern(
                    "yyyy-MM-dd HH:mm:ss");

    // Print information message
    public static void info(String message) {

        printLog("INFO", message);
    }

    // Print error message
    public static void error(String message) {

        printLog("ERROR", message);
    }

    // Common logging method
    private static void printLog(
            String logType,
            String message) {

        // Get current date and time
        String currentTime =
                LocalDateTime.now()
                        .format(timeFormatter);

        // Print formatted log
        System.out.println(
                "[" + currentTime + "] "
                        + "[" + logType + "] "
                        + message);
    }
}