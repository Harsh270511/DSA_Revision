package Fourloops;
import java.util.Scanner;

public class factorial {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int num = sc.nextInt();

    int a = 0;
    int b = 1;
    int c = 0;
    System.out.print(a + " " + b+" ");
    for (int i = 0; i < num - 2; i++) {
      c = a + b;
      a = b;
      b = c;
      System.out.print(c + " ");
    }
  }
}
