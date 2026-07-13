# Broadcast Server

A command-line (CLI) based real-time broadcast server built with **Java** and **WebSockets**. The application allows multiple clients to connect to a server, send messages, and receive broadcasts instantly from all connected clients.

This project demonstrates the fundamentals of WebSocket communication, persistent client-server connections, and real-time messaging.

---

## Features

* Real-time communication using WebSockets
* CLI-based server and client
* Multiple clients can connect simultaneously
* Broadcast messages to all connected clients
* User registration with usernames
* Join and leave chat notifications
* Graceful handling of client disconnections
* Thread-safe user management using `ConcurrentHashMap`
* Packaged as a single executable JAR using the Maven Shade Plugin

---

## Technologies Used

* Java 21
* Maven
* Java-WebSocket
* SLF4J
* Logback

---

## Project Structure

```text
src
├── main
│   ├── java
│   │   └── com.raphael.broadcast
│   │       ├── client
│   │       │   └── BroadcastClient.java
│   │       ├── server
│   │       │   └── BroadcastServer.java
│   │       ├── util
│   │       │   └── Constants.java
│   │       ├── CommandParser.java
│   │       └── Main.java
│   └── resources
└── test
```

---

## How It Works

1. The server starts and listens for incoming WebSocket connections.
2. Clients connect to the server.
3. Each client enters a username.
4. The username is registered with the server.
5. Clients can send chat messages.
6. The server broadcasts each message to every connected client in real time.
7. When a client disconnects, the server removes it from the active user list and notifies the remaining clients.

---

## Getting Started

### Prerequisites

* Java 21 or later
* Maven 3.9+

---

### Clone the Repository

```bash
git clone https://github.com/Oche1-deals/Broadcast-Server-CLI.git
cd broadcast-server
```

---

### Build the Project

```bash
mvn clean package
```

This generates an executable JAR inside the `target` directory.

---

## Running the Application

### Start the Server

```bash
java -jar target/broadcast-server-1.0.0.jar start
```

Example output:

```text
Listening on port 8080
Broadcast Server started successfully.
```

---

### Connect a Client

Open another terminal and run:

```bash
java -jar target/broadcast-server-1.0.0.jar connect
```

Example:

```text
Connected to the server.
Enter your username:
John
```

Open additional terminals to connect more clients.

---

## Example Conversation

Client 1

```text
Enter your username:
Oche

*** John joined the chat ***

John: Hello everyone
```

Client 2

```text
Enter your username:
John

Hello everyone
```

Server

```text
Listening on port 8080

Client connected: /127.0.0.1:57023
*** Oche joined the chat ***

Client connected: /127.0.0.1:57025
*** John joined the chat ***

John: Hello everyone
```

---

## Commands

### Start the Server

```bash
broadcast-server start
```

Equivalent during development:

```bash
java -jar target/broadcast-server-1.0.0.jar start
```

---

### Connect as a Client

```bash
broadcast-server connect
```

Equivalent during development:

```bash
java -jar target/broadcast-server-1.0.0.jar connect
```

---

## Concepts Demonstrated

* WebSocket protocol
* Persistent client-server connections
* Event-driven programming
* Client/server architecture
* Real-time message broadcasting
* Concurrent programming
* Thread-safe collections (`ConcurrentHashMap`)
* Command-line application development
* Maven packaging with the Shade Plugin

---

## Future Improvements

Possible enhancements include:

* Authentication and login
* Private messaging
* Chat rooms
* Message history with a database
* JSON-based messaging protocol
* Message timestamps
* User presence (online/offline)
* Duplicate username validation
* Emoji support
* File sharing

---

## Learning Objectives

This project was built to understand:

* How WebSockets differ from traditional REST APIs
* How real-time applications maintain persistent connections
* How servers manage multiple simultaneous clients
* How messages are broadcast to connected users
* How client-server communication works in event-driven systems

---
Developed by :Odoh Raphael

## Project Link

Link: https://roadmap.sh/projects/broadcast-server
