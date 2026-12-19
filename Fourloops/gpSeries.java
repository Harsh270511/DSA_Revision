package Fourloops;
import java.util.Scanner;

public class gpSeries {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the value of a: ");
    int a= sc.nextInt();
    System.out.print("enter the value of r: ");
    int r= sc.nextInt();
    System.out.print("enter the value of number terms: ");
    int n=sc.nextInt();

    int term=a;
    for(int i=1; i<=n;i++){
      System.out.print(term+" ");
      term *=(int)Math.pow(r,i);
    
    }
  }
}
