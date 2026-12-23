import java.io.Serializable;

//Card will send information
public class Card implements Serializable {
   private int value;
   private String name;
   private String suit;

   public Card(int value, String name, String suit) {
      this.value = value;
      this.name = name;
      this.suit = suit;

   }

   public String getSuit() {
      return suit;
   }

   public String getName() {
      return name;
   }

   public int getValue() {
      return value;
   }

   public String toString() {
      return value + " " + name + " " + suit;
   }

   public int setValue(String name) {
      int v = 0;
      if (name.equals("J")) {
         v = 11;
      } else if (name.equals("Q")) {
         v = 12;
      } else if (name.equals("K")) {
         v = 13;
      } else if (name.equals("A")) {
         v = 1;
      } else {
         v = Integer.parseInt(name);
      }
      return v;
   }

   public boolean equals(Object o) {
      Card c = (Card) o;
      return (toString().equals(c.toString()));
   }

   public Card winnerCard(Object o) {
      Card c = (Card) o;
      if (value == c.getValue())
         return null; // if this is the result, CLASH happens
      if (name.equals("A")) {
         return (c.getValue() > 10 ? this : c);
      }
      // if the result is jack have the jack stay on the board
      return (value > c.getValue() ? this : c);
   }

}