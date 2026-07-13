package com.raphael.broadcast.server;

import java.net.InetSocketAddress;

import org.java_websocket.WebSocket;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.server.WebSocketServer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class BroadcastServer extends WebSocketServer {

    private final Map<WebSocket, String> usernames = new ConcurrentHashMap<>();

    public BroadcastServer(InetSocketAddress address) {
        super(address);
    }

    @Override
    public void onOpen(WebSocket conn, ClientHandshake handshake) {
        System.out.println("Client connected: "
                + conn.getRemoteSocketAddress());
    }

    @Override
    public void onClose(WebSocket conn, int code, String reason, boolean remote) {

        String username = usernames.remove(conn);

        if (username != null) {

            String leaveMessage = "*** " + username + " left the chat ***";

            System.out.println(leaveMessage);

            broadcast(leaveMessage);
        }

        System.out.println("Client disconnected: " + conn.getRemoteSocketAddress());

    }

    @Override
    public void onMessage(WebSocket conn, String message) {

        if (message.startsWith("USERNAME:")) {

            if (!usernames.containsKey(conn)) {

                String username = message.substring("USERNAME:".length()).trim();

                usernames.put(conn, username);

                String joinMessage = "*** " + username + " joined the chat ***";

                System.out.println(joinMessage);

                broadcast(joinMessage);

            }

            return;
        }

        String username = usernames.getOrDefault(conn, "Unknown");

        String broadcastMessage = username + ": " + message;

        System.out.println(broadcastMessage);

        broadcast(broadcastMessage);

    }

    @Override
    public void onError(WebSocket conn, Exception ex) {

        System.err.println("Error: " + ex.getMessage());

        if (ex != null) {
            ex.printStackTrace();
        }
    }

    @Override
    public void onStart() {
        System.out.println("Broadcast Server started successfully.");
    }
}