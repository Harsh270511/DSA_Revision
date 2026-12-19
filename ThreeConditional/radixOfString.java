package ThreeConditional;

import java.util.Scanner;

public class radixOfString {
  public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);

    System.out.print("Enter the number: ");
    String num=sc.nextLine();

    if(num.matches("[01]+")){
      System.out.println("Binary redix-2 ");
    }
    else if(num.matches("[0-7]+")){
        System.out.println("Octal redix-8");
    }
    else if(num.matches("[0-9 a-f A-F]+")){
      System.out.println("Hexadecimal redix-16");
    }
    else{
      System.out.println("Decimal redix-10");
    }
    }
    
  }

