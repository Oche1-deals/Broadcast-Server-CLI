package com.raphael.broadcast.command;

import com.raphael.broadcast.server.BroadcastServer;
import com.raphael.broadcast.util.Constants;

import java.net.InetSocketAddress;
import java.net.URI;

import com.raphael.broadcast.client.BroadcastClient;

public class CommandParser {

    public static void parse(String[] args) {

        if (args.length == 0) {
            printUsage();
            return;
        }

        String command = args[0].toLowerCase();

        switch (command) {

            case "start":
                BroadcastServer server =
                        new BroadcastServer(
                                new InetSocketAddress(Constants.PORT));

                server.start();

                System.out.println("Listening on port "
                        + Constants.PORT);

                break;

            case "connect":

                BroadcastClient client =
                        new BroadcastClient(
                                URI.create(Constants.SERVER_URI));

                client.start();

                break;

            default:
                System.out.println("Unknown command: " + command);
                printUsage();
        }
    }

    private static void printUsage() {
        System.out.println("""
                Usage:

                  start      Start the broadcast server
                  connect    Connect to the broadcast server
                """);
    }
}