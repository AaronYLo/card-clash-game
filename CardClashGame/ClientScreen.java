import java.awt.*;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.event.*;
import java.net.*;
import java.io.*;
import java.awt.image.BufferedImage;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

//CURRENT PROBLEM:
// CANT USE RESTART BUTTON

public class ClientScreen extends JPanel implements ActionListener, KeyListener {
   private JButton hit, restart, start, endTurn, chooseCards;
   private JTextField c1Field, c2Field, c3Field;
   private boolean gameStarted, cardsPicked, hitted, turnEnded, restarted, gameEnded, clash;
   private Socket socket;
   private ObjectOutputStream outObj;
   private ObjectInputStream inObj;
   private String hostName = "localhost";
   // 10.210.96.251
   private int portNumber = 1024;
   private int currentVictor, playerNumber, timesHit;
   private Game game;
   private int gameSync = 0;

   public ClientScreen() {
      setLayout(null);

      game = new Game();
      currentVictor = game.victor();

      gameStarted = false;
      hitted = false;
      turnEnded = false;
      restarted = false;
      cardsPicked = false;
      clash = false;
      playerNumber = 2;// default until changed to 1

      start = new JButton("Start Game");
      start.setFont(new Font("Trattatello", Font.BOLD, 50));
      start.setBounds(350, 450, 300, 60);
      this.add(start);
      start.addActionListener(this);
      start.setVisible(true);
      hit = new JButton("Hit");
      hit.setFont(new Font("Arial Narrow", Font.BOLD, 20));
      hit.setBounds(0, 0, 100, 30);
      this.add(hit);
      hit.addActionListener(this);
      hit.setVisible(false);
      endTurn = new JButton("End Turn");
      endTurn.setFont(new Font("Arial Narrow", Font.BOLD, 20));
      endTurn.setBounds(0, 0, 100, 30);
      this.add(endTurn);
      endTurn.addActionListener(this);
      endTurn.setVisible(false);
      restart = new JButton("Restart Game");
      restart.setFont(new Font("Arial Narrow", Font.BOLD, 20));
      restart.setBounds(700, 0, 195, 30);
      this.add(restart);
      restart.addActionListener(this);
      restart.setVisible(false);

      chooseCards = new JButton("Set Card Locations");
      chooseCards.setFont(new Font("Arial Narrow", Font.BOLD, 20));
      chooseCards.setBounds(0, 0, 300, 30);
      this.add(chooseCards);
      chooseCards.addActionListener(this);
      chooseCards.setVisible(false);

      c1Field = new JTextField("25");
      c1Field.setFont(new Font("Arial", Font.BOLD, 20));
      c1Field.setBounds(0, 60, 30, 30); // sets the location and size
      c1Field.addActionListener(this); // add the listener
      this.add(c1Field); // add to JPanel
      c1Field.setVisible(false);

      c2Field = new JTextField("24");
      c2Field.setFont(new Font("Arial", Font.BOLD, 20));
      c2Field.setBounds(200, 60, 30, 30); // sets the location and size
      c2Field.addActionListener(this); // add the listener
      this.add(c2Field); // add to JPanel
      c2Field.setVisible(false);

      c3Field = new JTextField("23");
      c3Field.setFont(new Font("Arial", Font.BOLD, 20));
      c3Field.setBounds(400, 60, 30, 30); // sets the location and size
      c3Field.addActionListener(this); // add the listener
      this.add(c3Field); // add to JPanel
      c3Field.setVisible(false);

      this.setVisible(true);
      setFocusable(true);
      addKeyListener(this);
      repaint();

   }

   @Override
   public Dimension getPreferredSize() {
      // Sets the size of the panel
      return new Dimension(1000, 800);
   }

   @Override
   public void paintComponent(Graphics g) {
      super.paintComponent(g);

      g.setColor(Color.green);
      g.fillRect(0, 0, 1000, 800);

      g.setColor(Color.BLACK);

      if (!gameStarted && !cardsPicked) {
         g.setFont(new Font("Trattatello", Font.PLAIN, 100));
         g.drawString("CARD", 400, 350);
         g.drawString("CLASH", 380, 450);
      }

      if (!cardsPicked && gameStarted) {
         g.setFont(new Font("Big Caslon", Font.PLAIN, 15));
         g.setColor(Color.BLACK);
         g.drawString(
               "Player " + playerNumber + " you must choose 3 numbers from 0 (bottom of deck) to 25 (top of deck)", 5,
               500);
         g.drawString("Rules of Card Clash: ", 5, 600);
         g.drawString("Each person has a deck, the winner is whoever has all the cards or more cards if y is pressed",
               5, 615);
         g.drawString("Both players must press the hit button to draw cards", 5, 630);
         g.drawString("High card wins and A is the lowest while K is the highest", 5, 645);
         g.drawString("Special cards: Ace beats K, Q, and J, and a Jack will stay on the board until taken down", 5,
               660);
         if (playerNumber == 1) {
            drawCard(game.sort(game.getDeck1()).get(0), g, 5, 100, true);
            drawCard(game.sort(game.getDeck1()).get(1), g, 200, 100, true);
            drawCard(game.sort(game.getDeck1()).get(2), g, 400, 100, true);
         } else if (playerNumber == 2) {
            drawCard(game.sort(game.getDeck2()).get(0), g, 5, 100, true);
            drawCard(game.sort(game.getDeck2()).get(1), g, 200, 100, true);
            drawCard(game.sort(game.getDeck2()).get(2), g, 400, 100, true);
         }
      }

      if (!cardsPicked && restarted) {
         g.setFont(new Font("Big Caslon", Font.PLAIN, 15));
         g.setColor(Color.BLACK);
         g.drawString(
               "Player " + playerNumber + " you must choose 3 numbers from 0 (bottom of deck) to 25 (top of deck)", 5,
               500);
         g.drawString("Rules of Card Clash: ", 5, 600);
         g.drawString("Each person has a deck, the winner is whoever has all the cards or more cards if y is pressed",
               5, 615);
         g.drawString("Both players must press the hit button to draw cards", 5, 630);
         g.drawString("High card wins and A is the lowest while K is the highest", 5, 645);
         g.drawString("Special cards: Ace beats K, Q, and J, and a Jack will stay on the board until taken down", 5,
               660);
         if (playerNumber == 1) {
            drawCard(game.sort(game.getDeck1()).get(0), g, 5, 100, true);
            drawCard(game.sort(game.getDeck1()).get(1), g, 200, 100, true);
            drawCard(game.sort(game.getDeck1()).get(2), g, 400, 100, true);
         } else if (playerNumber == 2) {
            drawCard(game.sort(game.getDeck2()).get(0), g, 5, 100, true);
            drawCard(game.sort(game.getDeck2()).get(1), g, 200, 100, true);
            drawCard(game.sort(game.getDeck2()).get(2), g, 400, 100, true);
         }
      }

      if (cardsPicked && gameStarted && currentVictor == 0) {
         g.setColor(Color.BLACK);
         g.setFont(new Font("Big Caslon", Font.PLAIN, 12));

         g.drawString("Player " + playerNumber, 5, 600);
         int x = 5;
         for (int i = 0; i < game.getDeck1().size(); i++) {
            drawCard(game.getDeck1().get(i), g, x, 200, false);
            x += 1;
         }
         x = 5;
         for (int i = 0; i < game.getDeck2().size(); i++) {
            drawCard(game.getDeck2().get(i), g, x, 400, false);
            x += 1;
         }

         x = 200;
         for (int i = 0; i < game.getP1Hand().size(); i++) {
            drawCard(game.getP1Hand().get(i), g, x, 200, true);
            x += 110;
         }
         x = 200;
         for (int i = 0; i < game.getP2Hand().size(); i++) {
            drawCard(game.getP2Hand().get(i), g, x, 400, true);
            x += 110;
         }
         g.setColor(Color.BLACK);
         g.setFont(new Font("Big Caslon", Font.PLAIN, 12));
         g.drawString(game.getDeck1().size() + " cards in Player 1 deck", 5, 200);
         g.drawString(game.getDeck2().size() + " cards in Player 2 deck", 5, 400);
      }
      if (gameEnded) {
         g.setColor(Color.BLACK);
         g.setFont(new Font("Trattatello", Font.PLAIN, 50));
         if (game.getDeck1().size() > game.getDeck2().size()) {
            g.drawString("Player " + 1 + " Wins!", 250, 425);
         } else if (game.getDeck1().size() < game.getDeck2().size()) {
            g.drawString("Player " + 2 + " Wins!", 250, 425);
         } else {
            g.drawString("Draw", 250, 425);
         }

      }
      if (clash) {
         g.setFont(new Font("Big Caslon", Font.PLAIN, 50));
         g.setColor(Color.RED);

         g.drawString("CLASH!", 5, 650);
         g.setFont(new Font("Big Caslon", Font.PLAIN, 15));
         g.setColor(Color.BLACK);
         g.drawString("Special cards, the Jack and Ace, lose their special effects", 5, 665);
         g.drawString("Whoever has the strongest hand wins", 5, 680);
         g.drawString("Keep hitting until the stronger hand is declared", 5, 695);

      }
   }

   public void hitSound() {
      try {
         URL url = this.getClass().getClassLoader().getResource("hit.wav");
         Clip clip = AudioSystem.getClip();
         clip.open(AudioSystem.getAudioInputStream(url));
         clip.start();
      } catch (Exception exc) {
         exc.printStackTrace(System.out);
      }
   }

   public void clashSound() {
      try {
         URL url = this.getClass().getClassLoader().getResource("clash.wav");
         Clip clip = AudioSystem.getClip();
         clip.open(AudioSystem.getAudioInputStream(url));
         clip.start();
      } catch (Exception exc) {
         exc.printStackTrace(System.out);
      }
   }

   public void winSound() {
      try {
         URL url = this.getClass().getClassLoader().getResource("win.wav");
         Clip clip = AudioSystem.getClip();
         clip.open(AudioSystem.getAudioInputStream(url));
         clip.start();
      } catch (Exception exc) {
         exc.printStackTrace(System.out);
      }
   }

   @Override
   public void actionPerformed(ActionEvent e) {
      if (e.getSource() == start) {
         try {
            outObj.reset();
            outObj.writeObject("READY");
            System.out.println("Ready");
         } catch (IOException e1) {
            System.out.println(e1);
         }
      } else if (e.getSource() == chooseCards) {
         try {
            int i1 = Integer.parseInt(c1Field.getText());
            int i2 = Integer.parseInt(c2Field.getText());
            int i3 = Integer.parseInt(c3Field.getText());
            outObj.reset();
            outObj.writeObject("CHOSE:" + playerNumber + "-" + i1 + "," + i2 + "," + i3);
         } catch (IOException e1) {
            System.out.println(e1);
         }
      } else if (e.getSource() == hit) { // add new card
         try {
            outObj.reset();
            outObj.writeObject("READY HIT");
         } catch (IOException e1) {
            System.out.println(e1);
         }
      } else if (e.getSource() == endTurn) { // end turn
         try {
            outObj.reset();
            outObj.writeObject("READY END TURN");
         } catch (IOException e1) {
            System.out.println(e1);
         }
      } else if (e.getSource() == restart) {// restart game
         try {
            outObj.reset();
            outObj.writeObject("READY RESTART");
         } catch (IOException e1) {
            System.out.println(e1);
         }
      }

   }

   public void joinServer() throws IOException {
      try {
         socket = new Socket(hostName, portNumber);

         outObj = new ObjectOutputStream(socket.getOutputStream());
         outObj.flush();
         inObj = new ObjectInputStream(socket.getInputStream());
         outObj.writeObject("Connection Successful!");

         outObj.writeObject("Client connected successfully!");
         while (true) {
            try {
               Object inObject = inObj.readObject();
               System.out.println(inObject);
               System.out.println("game sync: " + gameSync);
               if (inObject instanceof Game && gameSync == 0) {
                  game = (Game) inObject;
                  start.setVisible(false);
                  restart.setVisible(true);
                  chooseCards.setVisible(true);
                  c1Field.setVisible(true);
                  c2Field.setVisible(true);
                  c3Field.setVisible(true);
                  gameStarted = true;
                  gameSync++;
                  repaint();
               } else if (inObject instanceof Game && gameSync % 2 == 1) {
                  game = (Game) inObject;
                  cardsPicked = true;
                  hit.setVisible(true);
                  endTurn.setVisible(false);
                  chooseCards.setVisible(false);
                  c1Field.setVisible(false);
                  c2Field.setVisible(false);
                  c3Field.setVisible(false);
                  start.setVisible(false);
                  gameSync++;
                  repaint();
               } else if (inObject instanceof Game && gameSync >= 2 && gameSync % 2 == 0) {
                  System.out.println(435);
                  game = (Game) inObject;
                  System.out.println(game);

                  restarted = true;
                  gameStarted = true;
                  cardsPicked = false;
                  hitted = false;
                  turnEnded = false;
                  gameEnded = false;
                  restart.setVisible(true);
                  chooseCards.setVisible(true);
                  c1Field.setVisible(true);
                  c2Field.setVisible(true);
                  c3Field.setVisible(true);
                  hit.setVisible(false);
                  endTurn.setVisible(false);
                  System.out.println("Cards Picked: " + cardsPicked);
                  gameSync++;
                  repaint();
               } else if (inObject instanceof Integer) {
                  playerNumber = (Integer) inObject;
                  System.out.println("I'm " + playerNumber);
                  repaint();
               } else if (inObject instanceof String) {
                  String message = (String) inObject;
                  if (message.equals("HIT")) {
                     hit.setVisible(false);
                     endTurn.setVisible(true);
                     game.hit();
                     hitSound();
                     clash = false;
                  } else if (message.equals("END TURN")) {
                     hit.setVisible(true);
                     endTurn.setVisible(false);
                     turnEnded = game.endTurn();
                     if (!turnEnded) {
                        clashSound();
                        clash = true;
                     }
                  } else if (message.equals("END GAME")) {
                     gameStarted = false;
                     gameEnded = true;
                     hit.setVisible(false);
                     winSound();
                  }
                  repaint();
               }
            } catch (ClassNotFoundException e) {
               System.err.println("Class does not exist" + e);
               e.printStackTrace();
               System.exit(1);
            } catch (IOException e) {
               e.printStackTrace();
               System.out.print(e);
               System.err.println("1 Couldn't get I/O for the connection to ");
               System.exit(1);

            }
            System.out.println("Still in loop");
         }
      } catch (IOException e) {
         e.printStackTrace();
         System.err.println("2 Couldn't get I/O for the connection to " + hostName);
         System.exit(1);
      }

   }

   public void drawCard(Card card, Graphics g, int x, int y, boolean revealed) {
      BufferedImage suitImage = new BufferedImage(30, 30, BufferedImage.TYPE_INT_ARGB);
      BufferedImage backImage = new BufferedImage(120, 180, BufferedImage.TYPE_INT_ARGB);
      String name = card.getName();
      String suit = card.getSuit();
      if (suit.equals("hearts")) {
         try {
            suitImage = new BufferedImage(30, 30, BufferedImage.TYPE_INT_ARGB);
            suitImage = ImageIO.read(new File("hearts.png"));
            backImage = new BufferedImage(120, 180, BufferedImage.TYPE_INT_ARGB);
            backImage = ImageIO.read(new File("redback.png"));
         } catch (IOException e) {
            System.out.println(e);
         }
      } else if (suit.equals("diamonds")) {
         try {
            suitImage = ImageIO.read(new File("diamonds.png"));
            backImage = ImageIO.read(new File("redback.png"));
         } catch (IOException e) {
            System.out.println(e);
         }
      } else if (suit.equals("clubs")) {
         try {
            suitImage = ImageIO.read(new File("clubs.png"));
            backImage = ImageIO.read(new File("blackback.png"));
         } catch (IOException e) {
            System.out.println(e);
         }
      } else if (suit.equals("spades")) {
         try {
            suitImage = ImageIO.read(new File("spades.png"));
            backImage = ImageIO.read(new File("blackback.png"));
         } catch (IOException e) {
            System.out.println(e);
         }
      }
      if (revealed) {
         g.setColor(Color.WHITE);
         g.fillRect(x, y, 120, 180);
         // draw name
         Font font = new Font("Trattatello", Font.PLAIN, 25);
         g.setFont(font);
         if (suit.equals("hearts") || suit.equals("diamonds")) {
            g.setColor(Color.RED);
         } else
            g.setColor(Color.BLACK);
         g.drawRect(x, y, 120, 180);
         g.drawString(name, x + 5, y + 30);
         g.drawString(name, x + 95, y + 170);
         // draw suit image
         g.drawImage(suitImage, x + 20, y + 47, null);
      } else {
         g.setColor(Color.WHITE);
         g.fillRect(x, y, 120, 180);
         if (suit.equals("hearts") || suit.equals("diamonds")) {
            g.setColor(Color.RED);
         } else
            g.setColor(Color.BLACK);
         g.drawImage(backImage, x, y, null);
      }
   }

   public void keyPressed(KeyEvent e) {
      if (e.getKeyCode() == 89) {
         try {
            outObj.reset();
            outObj.writeObject("END THE GAME");
            System.out.println("end the game");
         } catch (IOException e1) {
            System.out.println(e1);
         }
      }
      repaint();

   }

   public void keyReleased(KeyEvent e) {
   }

   public void keyTyped(KeyEvent e) {
   }

}