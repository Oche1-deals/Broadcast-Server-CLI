package com.raphael.broadcast.client;

import java.net.URI;
import java.util.Scanner;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;

public class BroadcastClient extends WebSocketClient {

    private String username;

    public BroadcastClient(URI serverUri) {
        super(serverUri);
    }

    @Override
    public void onOpen(ServerHandshake handshake) {
        System.out.println("Connected to the server.");
    }

    @Override
    public void onMessage(String message) {
        System.out.println();
        System.out.println(message);
        System.out.print("> ");
    }

    @Override
    public void onClose(int code, String reason, boolean remote) {
        System.out.println("Disconnected from the server.");
    }

    @Override
    public void onError(Exception ex) {
        System.err.println("Error: " + ex.getMessage());

        if (ex != null) {
            ex.printStackTrace();
        }
    }

    public void start() {

        try {

            connectBlocking();

            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter your username: ");

            username = scanner.nextLine();

            send("USERNAME:" + username);

            startInputLoop(scanner);

        } catch (InterruptedException e) {

            System.err.println("Connection interrupted.");
            Thread.currentThread().interrupt();

        }

    }

    private void startInputLoop(Scanner scanner) {

        while (true) {

            System.out.print("> ");

            String message = scanner.nextLine();
            if (message.isBlank()) {
                continue;
            }

            if ("exit".equalsIgnoreCase(message)) {

                close();

                scanner.close();

                break;

            }

            send(message);

        }

    }

}
