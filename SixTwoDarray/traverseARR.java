package SixTwoDarray;

public class traverseARR {
   public static void main(String[] args) {
    int[][] arr = { { 1, 2, 3, 4 }, { 5, 6, 7, 8 }, { 9, 10, 11, 12 } };

    for (int x[]: arr) {
      for (int y:x) {
        System.out.print(y+" ");
      }
      System.out.println();
    }
}
}
