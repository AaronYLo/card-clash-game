import java.io.Serializable;

public class Game implements Serializable {

   private DLList<Card> deck, deck1, deck2, p1Hand, p2Hand;
   private String[] suits = new String[] { "hearts", "diamonds", "clubs", "spades" };
   private String[] names = new String[] { "A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K" };
   private int currentTurn;

   public Game() {
      deck = new DLList<Card>();
      deck1 = new DLList<Card>();
      deck2 = new DLList<Card>();
      p1Hand = new DLList<Card>();
      p2Hand = new DLList<Card>();
      currentTurn = 1;

      // create and shuffle the decks
      for (int i = 0; i < names.length; i++) {
         for (int j = 0; j < suits.length; j++) {
            deck.add(new Card(setValue(names[i]), names[i], suits[j]));
         }
      }
      shuffle(deck);
      // split the deck into 2 decks, the discard pile will be right under the default
      // pile
      for (int i = 0; i < deck.size(); i += 2) {
         deck1.add(deck.get(i));
         deck2.add(deck.get(i + 1));
      }
      deck.clear();
      shuffle(deck1);
      shuffle(deck2);

   }

   public DLList<Card> getDeck1() {
      return deck1;
   }

   public DLList<Card> getDeck2() {
      return deck2;
   }

   public DLList<Card> getP1Hand() {
      return p1Hand;
   }

   public void rearrangeDeck1(int i1, int i2, int i3) {
      // a sorted copy to get the top 3 cards for deck 1
      // swap each of the top 3 cards with 3 indices of user choice
      DLList<Card> proxy1 = new DLList<Card>();
      for (int i = 0; i < deck1.size(); i++) {
         proxy1.add(deck1.get(i));
      }
      DLList<Card> sorted = sort(proxy1);
      System.out.println("1: " + deck1);

      Card old1 = deck1.get(i1);
      int in1 = deck1.indexOf(sorted.get(0));
      deck1.set(i1, sorted.get(0));
      deck1.set(in1, old1);

      Card old2 = deck1.get(i2);
      int in2 = deck1.indexOf(sorted.get(1));
      deck1.set(i2, sorted.get(1));
      deck1.set(in2, old2);

      Card old3 = deck1.get(i3);
      int in3 = deck1.indexOf(sorted.get(2));
      deck1.set(i3, sorted.get(2));
      deck1.set(in3, old3);
      System.out.println(deck1);
   }

   public void rearrangeDeck2(int i1, int i2, int i3) {
      // a sorted copy to get the top 3 cards for deck 2
      // swap each of the top 3 cards with 3 indices of user choice
      DLList<Card> proxy2 = new DLList<Card>();
      for (int i = 0; i < deck2.size(); i++) {
         proxy2.add(deck2.get(i));
      }
      DLList<Card> sorted = sort(proxy2);
      System.out.println("2: " + deck2);

      Card old1 = deck2.get(i1);
      int in1 = deck2.indexOf(sorted.get(0));
      deck2.set(i1, sorted.get(0));
      deck2.set(in1, old1);

      Card old2 = deck2.get(i2);
      int in2 = deck2.indexOf(sorted.get(1));
      deck2.set(i2, sorted.get(1));
      deck2.set(in2, old2);

      Card old3 = deck2.get(i3);
      int in3 = deck2.indexOf(sorted.get(2));
      deck2.set(i3, sorted.get(2));
      deck2.set(in3, old3);
   }

   public DLList<Card> sort(DLList<Card> cards) {
      // greatest to least
      DLList<Card> c = new DLList<Card>();
      for (int i = 0; i < cards.size(); i++) {
         c.add(cards.get(i));
      }
      for (int i = 0; i < c.size() - 1; i++) {
         for (int j = 0; j < c.size() - 1 - i; j++) {
            if (c.get(j).getValue() < c.get(j + 1).getValue()) {
               Card temp = c.get(j);
               Card temp2 = c.get(j + 1);
               c.set(j, temp2);
               c.set(j + 1, temp);
            }
         }
      }
      return c;
   }

   public DLList<Card> getP2Hand() {
      return p2Hand;
   }

   public void restart() {
      // reset everything
      p1Hand.clear();
      p2Hand.clear();
      deck.clear();
      deck1.clear();
      deck2.clear();
      for (int i = 0; i < names.length; i++) {
         for (int j = 0; j < suits.length; j++) {
            deck.add(new Card(setValue(names[i]), names[i], suits[j]));
         }
      }
      shuffle(deck);
      for (int i = 0; i < deck.size(); i++) {
         Card card = deck.get(i);
         if (i % 2 == 0) {
            deck1.add(card);
         } else {
            deck2.add(card);
         }
      }
   }

   public void nextTurn() {
      currentTurn = (currentTurn == 1) ? 2 : 1;
   }

   public int getCurrentTurn() {
      return currentTurn;
   }

   public void hit() {
      // cards drawn from both decks
      // just in case there is a jack, the player with the jack doesn't add a new card

      if (p1Hand.size() > 0 && p2Hand.size() > 0) {
         if (p1Hand.get(0).getValue() == 11 && p2Hand.get(0).getValue() == 11) {
            p1Hand.add(deck1.get(deck1.size() - 1));
            deck1.remove(deck1.size() - 1);
            p2Hand.add(deck2.get(deck2.size() - 1));
            deck2.remove(deck2.size() - 1);
            return;
         }
      }
      // for clashes
      if (p1Hand.size() > 0) {
         if (p1Hand.get(0).getValue() != 11) {
            p1Hand.add(deck1.get(deck1.size() - 1));
            deck1.remove(deck1.size() - 1);
         }
      } else {
         p1Hand.add(deck1.get(deck1.size() - 1));
         deck1.remove(deck1.size() - 1);
      }
      if (p2Hand.size() > 0) {
         if (p2Hand.get(0).getValue() != 11) {
            p2Hand.add(deck2.get(deck2.size() - 1));
            deck2.remove(deck2.size() - 1);
         }
      } else {
         p2Hand.add(deck2.get(deck2.size() - 1));
         deck2.remove(deck2.size() - 1);
      }
   }

   public boolean endTurn() {
      // high card wins but with special cards (A and J) mattering
      if (p1Hand.size() == 1) {
         Card one = p1Hand.get(0);
         Card two = p2Hand.get(0);
         if (one.winnerCard(two) == null) {
            return false;
         } else if (one.winnerCard(two).equals(one)) {
            deck1.add(0, two);
            p2Hand.remove(0);
            if (one.getValue() != 11) { // not jack
               deck1.add(0, one);
               p1Hand.remove(0);
            }
            return true;
         } else {
            deck2.add(0, one);
            p1Hand.remove(0);
            if (two.getValue() != 11) {
               deck2.add(0, two);
               p2Hand.remove(0);
            }
            return true;
         }
      } else if (p1Hand.size() > 1) {
         // special cards don't matter, highest value hand wins
         if (hand1Value() > hand2Value()) {
            for (int i = 0; i < p1Hand.size(); i++) {
               deck1.add(0, p1Hand.get(i));
            }
            p1Hand.clear();
            for (int i = 0; i < p2Hand.size(); i++) {
               deck1.add(0, p2Hand.get(i));
            }
            p2Hand.clear();
            return true;
         } else if (hand1Value() < hand2Value()) {
            for (int i = 0; i < p1Hand.size(); i++) {
               deck2.add(0, p1Hand.get(i));
            }
            p1Hand.clear();
            for (int i = 0; i < p2Hand.size(); i++) {
               deck2.add(0, p2Hand.get(i));
            }
            p2Hand.clear();
            return true;
         } else {
            return false;
         }
      }
      return true;

   }

   public int victor() {
      if (deck1.size() == 0) {
         return 2;
      } else if (deck2.size() == 0) {
         return 1;
      }
      return 0;
   }

   private void shuffle(DLList<Card> cards) {
      for (int i = 0; i < cards.size(); i++) {
         int randomIndex = (int) (Math.random() * cards.size());
         Card temp = cards.get(i);
         cards.set(i, cards.get(randomIndex));
         cards.set(randomIndex, temp);
      }
   }

   public int setValue(String name) {
      // get the numeric value from the display value
      int index = -1;
      for (int i = 0; i < names.length; i++) {
         if (names[i].equals(name)) {
            index = i;
            break;
         }
      }
      return 1 + index;
   }

   public int hand1Value() {
      int h1Value = 0;
      for (int i = 0; i < p1Hand.size(); i++) {
         h1Value += p1Hand.get(i).getValue();
      }
      return h1Value;
   }

   public int hand2Value() {
      int h2Value = 0;
      for (int i = 0; i < p2Hand.size(); i++) {
         h2Value += p2Hand.get(i).getValue();
      }
      return h2Value;
   }

   public String toString() {
      return "game: " + hand1Value() + " vs. " + hand2Value();
   }
}