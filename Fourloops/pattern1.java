package Fourloops;
public class pattern1 {
  public static void main(String[] args) {
    int a = 5;
    int b = 5;
    int val = 0;

    for (int i = 1; i <= a; i++) {
      for (int j = 1; j <= b; j++) {
        ++val;
        System.out.format("%02d ", val);
      }
      System.out.println();
    }
  }
}
