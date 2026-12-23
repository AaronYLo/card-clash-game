
//https://docs.google.com/document/d/1BgqwwsxNJ0YimdOO3gOsqZOHR9XN6g_Mu4hP-NqlkHI/edit
import java.util.Iterator;
import java.lang.Iterable;


public class MyArrayList<E>{
   private Object[] list;
   private int size;
   private int capacity;


   public MyArrayList() {
      size = 0;
      capacity = 10;
      list = new Object[capacity];
   }

   public boolean add(E obj) {
      if (size == capacity) {
         capacity += 10;
         Object[] newList = new Object[capacity];

         for (int i = 0; i < size + 1; i++) {
            newList[i] = list[i];
         }
         list = new Object[capacity];
         list = newList;
      }

      list[size] = obj;
      size++;

      return true;

   }

   public void add(int index, E obj) {
      if (size == capacity) {
         capacity += 10;
         Object[] newList = new Object[capacity];
         for (int i = 0; i < index; i++) {
            newList[i] = list[i];
         }
         list = new Object[capacity];
         list = newList;

      }

      for (int i = size; i > index; i--) {
         list[i] = list[i - 1];
      }
      list[index] = obj;
      size++;

   }

   public E get(int index) {
      return (E) list[index];
   }

   public E remove(int num) {
      for (int i = num; i < size; i++) {
         list[i] = list[i + 1];
      }
      list[size] = null;
      size--;

      return (E) list[num];
   }

   public E remove(E obj) {
      int index = -1;
      for (int i = 0; i < size; i++) {

         if (obj.equals(list[i])) {
            index = i;
         }
      }
      if (index == -1) {
         return null;
      }
      for (int i = index; i < size; i++) {
         list[i] = list[i + 1];
      }
      list[size] = null;
      size--;
      return (E) list[index];

   }

   public void set(int index, E obj) {
      list[index] = obj;
   }

   public String toString() {
      String line = "";

      for (int i = 0; i < size; i++) {
         line += i + 1 + ". ";
         line += list[i];
         if (i < size - 1) {
            line += "\n";
         }
      }

      return line;
   }

   public int size() {
      return size;
   }

   

}