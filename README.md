# CS-19300-Final-Project
# Multiplayer Connect Four

Multiplayer Connect Four across two different machines

## The Problem

Can't play connect four without being in person. 
Can't play without buying the physical game.

## How It Works

One machine creates the server and join as a client. Another machine can then join the server. Each client will wait on the other to make a move. Win conditions are checked every turn and a draw happens when there are no more moves available.

![System diagram](docs/SystemDiagram.png)

## Tech Stack

- **Language:**  Java
- **Libraries:** java.net.ServerSocket, java.net.Socket, java.net.SocketTimeoutException, java.io.IOException, java.io.ObjectOutputStream, java.io.ObjectInputStream;
- **External tools:** VSCode

## Setup


```java
git clone https://github.com/Kevin4615/CS-19300-Final-Project
cd CS-19300-Final-Project
```

## Usage
Video Walkthrough: https://www.youtube.com/watch?v=zZderxFz5v8

```java
java GameServer.java (Port number)
java GameClient.java (IP Address) (Port number)
// On another machine
java GameClient.java (IP Address) (Port number)
```

## Roadmap

- [x] Create server and clients
- [ ] Add move history
- [ ] Add draw and move undo proposals

## Author

Kevin Gu, https://github.com/Kevin4615
