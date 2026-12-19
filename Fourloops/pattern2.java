package Fourloops;
public class pattern2 {
  public static void main(String[] args) {

    int cnt = 0;

    for (int i = 1; i <= 5; i++) {
      for (int j = 1; j <= 5-i+1; j++) {
        // ++cnt;
        System.out.print(j+" ");
      }
      System.out.println();
    }
  }
}
