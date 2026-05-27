#!/bin/bash

# Create bin folder
mkdir -p bin

echo "Compiling Java files..."

# Compile all Java files
javac -d bin $(find src/main/java -name "*.java")

# Check if compilation successful
if [ $? -eq 0 ]; then

    echo "Compilation successful!"

    # Run server
    if [ "$1" == "server" ]; then

        java -cp bin com.chat.server.ChatServer

    # Run console client
    elif [ "$1" == "client-console" ]; then

        java -cp bin com.chat.client.ChatClient

    # Run GUI client
    elif [ "$1" == "client-gui" ]; then

        java -cp bin com.chat.client.ClientGUI

    else

        echo "Usage:"
        echo "./build.sh server"
        echo "./build.sh client-console"
        echo "./build.sh client-gui"

    fi

else

    echo "Compilation failed!"

fi