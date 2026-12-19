package OneBasics;
import java.util.Scanner;

public class area2 {
  public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    float a= sc.nextFloat();
    float b= sc.nextFloat();
    float c= sc.nextFloat();

    float s=(a+b+c)*(0.5f);
    float ans= s*(s-a)*(s-b)*(s-c);

    double area=Math.sqrt(ans);
    System.out.println(area);


  }
}
