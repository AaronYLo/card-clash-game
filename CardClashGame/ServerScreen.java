import java.awt.*;
import javax.swing.*;
import java.net.*;
import java.io.*;

// The server should have a simple graphical component displaying the ip address and how connections there are.
// 
public class ServerScreen extends JPanel {
   // private JTextField myText;
   private Manager manager;
   private ObjectOutputStream outObj;
   private ObjectInputStream inObj;
   private String chatMessage;
   private int threadNum = 0;
   private int portNumber = 1024;
   private String hostName = "localhost";
   private int currentVictor;
   private Game game;

   // this is the main class that uses manager. "10.210.96.251"

   public ServerScreen() {
      this.setLayout(null);
      this.setFocusable(true);

      chatMessage = "";

      // myText = new JTextField("");
      // myText.setFont(new Font("Arial Narrow", Font.BOLD, 20));
      // myText.setBounds(500, 200, 200, 30); // sets the location and size
      // myText.addActionListener(this); // add the listener
      // this.add(myText); // add to JPanel
      manager = new Manager();

      repaint();
   }

   @Override
   public Dimension getPreferredSize() {
      return new Dimension(1000, 800);
   }

   @Override
   public void paintComponent(Graphics g) {
      super.paintComponent(g);
      g.setColor(Color.green);
      g.fillRect(0, 0, 1000, 800);
      g.setColor(Color.BLACK);
      // myText.setFont(new Font("Arial Narrow", Font.BOLD, 15));
      int y = 30;

      g.drawString("Number of connections: " + threadNum, 550, 20);
      g.drawString("IP Address: " + hostName, 550, 50);
   }

   /*
    * public void actionPerformed(ActionEvent e) {
    * 
    * if (e.getSource() == myText) {
    * String sendText = myText.getText();
    * chat.add(sendText);
    * if (out != null) {
    * out.println(sendText);
    * System.out.println(sendText);
    * myText.setText("");
    * }
    * }
    * 
    * repaint();
    * }
    */

   public void startServer() throws IOException {
      ServerSocket server = new ServerSocket(portNumber);

      try {
         while (true) {
            System.out.println("Waiting for a connection");
            Socket socket = server.accept(); // Accept every new client here
            repaint();
            System.out.println("[ServerScreen.startServer] Connected!");

            ServerThread st = new ServerThread(socket, manager);
            Thread thread = new Thread(st);
            thread.start();

            manager.add(st);
            System.out.println("Accepted socket from: " + socket.getInetAddress());
            threadNum = manager.size();
            //manager.broadcastObj(game);
            repaint();
            // if (threadNum == 2) {
            // break;
            // }

         }
      } catch (IOException e) {
         System.out.println("Server error: " + e.getMessage());
      }
   }
}
