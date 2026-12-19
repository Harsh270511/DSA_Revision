package Fourloops;
import java.util.Scanner;

public class sumOfN {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int num = sc.nextInt();

    int cnt = 0;
    for (int i = 1; i <= num; i++) {
      cnt = cnt + i;
    }
    System.out.println(cnt);
  }
}
