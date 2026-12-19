package Fourloops;
import java.util.Scanner;

class apSeries{
  public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    System.out.print("Value of a: ");
    int a=sc.nextInt();
    System.out.print("Value of d: ");
    int d= sc.nextInt();
    System.out.print("Number of series: ");
    int num =sc.nextInt();

    int val=a;
    for(int i=1;i<=num; i++){ 
      System.out.print(val+" ");
      val +=d;
    }
  }
}