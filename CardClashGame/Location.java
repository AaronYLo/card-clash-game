import java.awt.*;

public class Location {
   private String ab, name;
   private int x, y;

   public Location(String a, String n, int x2, int y2) {
      ab = a;
      name = n;
      x = x2;
      y = y2;
   }

   public Location(String a, String n) {
      ab = a;
      name = n;
   }

   public void drawMe(Graphics g) {
      g.fillOval(x - 5, y - 5, 10, 10);
   }

   public boolean clickedOn(int xClick, int yClick) {
      return (xClick >= x - 5 && xClick <= x + 5 && yClick >= y - 5 && yClick <= y + 5);
   }

   public String getAb() {
      return ab;
   }

   public String getName() {
      return name;
   }

   public int getX() {
      return x;
   }

   public int getY() {
      return y;
   }

   public void setX(int x2) {
      x = x2;
   }

   public void setY(int y2) {
      y = y2;
   }

   public void setLocation(int x2, int y2) {
      x = x2;
      y = y2;
   }

   public int hashCode() {
      char i = Character.toLowerCase(ab.charAt(0));
      char ii = Character.toLowerCase(ab.charAt(1));
      char iii = Character.toLowerCase(ab.charAt(2));
      int ascii = (int) (676 * ((int) i - 97) + 26 * ((int) ii - 97) + (((int) iii - 97)));
      return ascii;
   }

   public boolean equals(Object o) {
      Location obj = (Location) o;
      if (obj.getAb().equals(ab)) {
         return true;
      }
      return false;
   }

   public String toString() {
      return (ab + "-" + name);
   }
}
