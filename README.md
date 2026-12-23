# card-clash-game
Card Clash is a two-player Java desktop card game I built from May to June 2025. Each player runs a separate Swing client. Both clients connect to a shared server, which handles each connection on its own thread and coordinates actions such as choosing cards, drawing cards, and ending turns.
I built this project as part of my high school’s Advanced Computer Science Honors course. Combines multithreading with data structures.

## Run locally
Install a JDK and open three terminal tabs in the project directory. In the first tab, compile the project and start the server:

```bash
javac *.java
java Server
```

In each of the other two tabs, start one client:

```bash
java Client
```

When the server window shows **2 connections**, click **Start Game** in both client windows. The server starts the match once both players are ready. For this local setup, both clients connect to `localhost` on port `1024`.

## Project structure
| Class | Role |
| --- | --- |
| `Server` | Launches the server application. |
| `ServerScreen` | Displays the connection count, listens for incoming sockets, and starts a worker thread for each client. |
| `ServerThread` | Handles communication with one client, receives player actions, and passes them to the manager. |
| `Manager` | Tracks connected clients, checks when both players are ready, coordinates game actions, and broadcasts game state. |
| `Client` | Launches the player application and connects it to the server. |
| `ClientScreen` | Renders the game interface, sends button actions to the server, and updates the display as messages arrive. |
| `Game` | Holds the shared game state and implements game rules. |
| `Card` | Represents an individual card. |
| `Location` | Defines a location object used by the project. |
| `MyArrayList` | Custom array-list implementation. |
| `DLList` and `DLListNode` | Custom doubly linked list and its node class. |
