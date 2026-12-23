import java.io.*;

public class Manager implements Serializable {
   private MyArrayList<ServerThread> clients;
   private Game game;

   public Manager() {
      clients = new MyArrayList<ServerThread>();
      game = new Game();
   }

   public int size() {
      return clients.size();
   }

   public void add(ServerThread st) {
      clients.add(st);
   }

   public void checkReady() {
      int count = 0;
      for (int i = 0; i < clients.size(); i++) {
         if (clients.get(i).getReady() == true) {
            count++;
         }
      }
      if (count == 2) {
         System.out.println("START GAME");
         broadcast(game);
      }
   }

   public void checkChoicesPicked(String message) {
      int count = 0;
      for (int i = 0; i < clients.size(); i++) {
         if (clients.get(i).getReadyCardsChosen() == true) {
            count++;
         }
      }
      String numbers = message.substring(message.indexOf("-") + 1);
      String[] array = numbers.split(",");
      int i1 = Integer.parseInt(array[0]);
      int i2 = Integer.parseInt(array[1]);
      int i3 = Integer.parseInt(array[2]);

      if (count == 1) {
         game.rearrangeDeck1(i1, i2, i3);

      } else if (count == 2) {
         game.rearrangeDeck2(i1, i2, i3);
         broadcast(game);
         System.out.println("CARDS PICKED");
         for (int i = 0; i < clients.size(); i++) {
            clients.get(i).setReadyCardsChosen(false);
         }
      }
   }

   public void checkHit() {
      int count = 0;
      for (int i = 0; i < clients.size(); i++) {
         if (clients.get(i).getHits() == true) {
            count++;
         }
      }
      if (count == 2) {
         broadcast("HIT");
         for (int i = 0; i < clients.size(); i++) {
            clients.get(i).setHits(false);
         }
      }
   }

   public void checkEndTurn() {
      int count = 0;
      for (int i = 0; i < clients.size(); i++) {
         if (clients.get(i).getEndTurns() == true) {
            count++;
         }
      }
      if (count >= 1) {
         broadcast("END TURN");
         for (int i = 0; i < clients.size(); i++) {
            clients.get(i).setEndTurns(false);
            clients.get(i).setHits(false);
         }
      }
   }

   public void checkRestart() {
      int count = 0;
      for (int i = 0; i < clients.size(); i++) {
         if (clients.get(i).getRestarts() == true) {
            count++;
         }
      }
      if (count == 2) {
         game.restart();
         broadcast(game);

         for (int i = 0; i < clients.size(); i++) {
            clients.get(i).setReady(false);
            clients.get(i).setRestarts(false);
            clients.get(i).setEndTurns(false);
            clients.get(i).setHits(false);
         }
      }
      System.out.println(count);
   }

   public void checkEndGame() {
      int count = 0;
      for (int i = 0; i < clients.size(); i++) {
         if (clients.get(i).getEndGames() == true) {
            count++;
         }
      }
      if (count == 1) {
         broadcast("END GAME");
         System.out.println("END GAME");
         for (int i = 0; i < clients.size(); i++) {
            clients.get(i).setEndGames(false);
         }

      }
   }

   public void remove(ServerThread st) {
      clients.remove(st);
   }

   public void broadcast(Object obj) {
      for (int i = 0; i < clients.size(); i++) {
         System.out.println("Sending to client: " + i + " " + obj);
         clients.get(i).send(obj);
      }
   }
}
