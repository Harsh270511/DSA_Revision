package SevenMethod;

public class primeNum {
  static boolean prime(int num) {

    for (int i = 2; i < num / 2; i++) {
      if (num % i == 0) {
        return false;
      }
    }
    return true;
  }

  public static void main(String[] args) {
    int num = 19;
    boolean ans = prime(num);
    if (ans) {
      System.out.println("prime number");
    } else {
      System.out.println("not prime number");
    }
  }
}
