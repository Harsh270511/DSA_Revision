package Fourloops;
import java.util.Scanner;

public class armStrong {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int num = sc.nextInt();
    int val = num;
    int ans=num;
    int cnt = 0;
    while (num > 0) {
      num /= 10;
      cnt++;
    }
    

    double armStrong = 0;
    while (val > 0) {
      int digit = val % 10;
      armStrong += Math.pow(digit, cnt);
      val /= 10;
    }

    if (armStrong == ans) {
      System.out.println("yes armStrong number");
    } else {
      System.out.println("not armStrong number");
    }
  }
}
