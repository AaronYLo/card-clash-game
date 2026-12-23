import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.net.*;
import java.io.*;
import javax.imageio.ImageIO;

//questions: I am a bit lost on the classwork and have a few questions. Why can't the clients see  each other?  

public class ServerThread implements Runnable {
   private Socket socket;
   private Manager manager;
   private ObjectOutputStream outObj;
   private ObjectInputStream inObj;
   private String hostName = "10.210.96.251";
   private int portNumber = 1024;
   private String name;
   private boolean ready = false;
   private boolean hit = false;
   private boolean endTurn = false;
   private boolean restart = false;
   private boolean gameEnded = false;
   private boolean cardsChosen = false;

   public ServerThread(Socket socket, Manager manager) {
      this.socket = socket;
      this.manager = manager;
   }

   public String getName() {
      return name;
   }

   public boolean getReady() {
      return ready;
   }

   public boolean getReadyCardsChosen() {
      return cardsChosen;
   }

   public boolean getHits() {
      return hit;
   }

   public boolean getEndTurns() {
      return endTurn;
   }

   public boolean getRestarts() {
      return restart;
   }

   public boolean getEndGames() {
      return gameEnded;
   }

   public void setReady(boolean b ) {
      ready = b;
   }

   public void setReadyCardsChosen(boolean b) {
       cardsChosen = b;
   }

   public void setHits(boolean b) {
       hit = b;
   }

   public void setEndTurns(boolean b) {
       endTurn=b;
   }

   public void setRestarts(boolean b) {
       restart = b;
   }

   public void setEndGames(boolean b) {
       gameEnded = b;
   }

   public void run() {
      try {
         outObj = new ObjectOutputStream(socket.getOutputStream());
         outObj.flush();
         inObj = new ObjectInputStream(socket.getInputStream());

         outObj.writeObject("Client connected successfully!");
         System.out.println("Client connected successfully! ");

         // name = in.readLine(); // First message is username
         // manager.broadcast(name + " has joined the chat.");

         while (true) {
            System.out.println("Waiting for an Object: ");
            if (manager.size() == 1) {
               send(Integer.valueOf(1));
            }

            Object inObject = inObj.readObject();
            if (inObject instanceof String) {
               String message = (String) inObject;
               if (message.equals("READY")) {
                  ready = true;
                  System.out.println("Recieved ready");
                  manager.checkReady();
               } else if (message.substring(0, 5).equals("CHOSE")) {
                  System.out.println("Recieved choices");
                  cardsChosen = true;
                  manager.checkChoicesPicked(message);
               } else if (message.equals("READY HIT")) {
                  hit = true;
                  System.out.println("Recieved hit");
                  manager.checkHit();
               } else if (message.equals("READY END TURN")) {
                  // ready, hit, endTurn, restart, gameEnded, cardsChosen;

                  endTurn = true;
                  System.out.println("Recieved end turn");
                  manager.checkEndTurn();
               } else if (message.equals("READY RESTART")) {
                  // ready, hit, endTurn, restart, gameEnded, cardsChosen;

                  restart = true;
                  System.out.println("Recieved restart");
                  manager.checkRestart();
               } else if (message.equals("END THE GAME")) {
                  // ready, hit, endTurn, restart, gameEnded, cardsChosen;

                  gameEnded = true;
                  restart = false;
                  endTurn = false;
                  hit = false;
                  System.out.println("Recieved restart");
                  manager.checkEndGame();
               }
            }
         }

      } catch (ClassNotFoundException e) {
         System.err.println("Class does not exist" + e);
         e.printStackTrace();
         System.exit(1);
      } catch (IOException e) {
         e.printStackTrace();
         System.out.print(e);
         System.err.println("1 Couldn't get I/O for the connection to "); // he moves, this happens
         System.exit(1);
      }
   }

   public void send(Object obj) {
      try {
         outObj.reset();
         outObj.writeObject(obj);
      } catch (IOException e) {
         System.out.print(e);
         System.err.println("1 Couldn't get I/O for the connection to "); // he moves, this happens
         System.exit(1);
      }
   }
}