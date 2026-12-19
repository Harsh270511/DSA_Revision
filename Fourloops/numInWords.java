package Fourloops;
import java.util.Scanner;

public class numInWords {
  public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    int num= sc.nextInt();

    String str="";

    int digit=0;
    while(num >0){
      digit=num %10;
      num /=10;

      str= str+digit;

    }

    for(int i=str.length()-1; i>=0;i--){
      char ch= str.charAt(i);

      switch (ch) {
        case '0':System.out.print("zero ");
          break;
        case '1':System.out.print("One ");
          break;
        case '2':System.out.print("Two ");
          break;
        case '3':System.out.print("Three ");
          break;
        case '4':System.out.print("Four ");
          break;
        case '5':System.out.print("Five ");
          break;
        case '6':System.out.print("Six ");
          break;
        case '7':System.out.print("Seven ");
          break;
        case '8':System.out.print("Eight ");
          break;
        case '9':System.out.print("Nine ");
          break;
        default:
          break;
      }
    }
  }
}
