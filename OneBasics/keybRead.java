package OneBasics;
// import java.lang.*;
import java.util.*;
class keybRead {
  public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);

    // int a,b,c;

    // System.out.println("Enter the two number to add");
    // a=sc.nextInt();
    // b=sc.nextInt();

    // c=a+b;
    // System.out.println("Addition of two number is :"+ c);

    String name;
    // int a;
    System.out.println("Enter your name: ");
    name=sc.nextLine();
    System.out.println("enter the number");
    // a=sc.nextInt();
    // System.out.println("The number is: "+a);
    System.out.println("Your name is: "+ name);


    // int a;
    // if(sc.hasNextByte()){
    //   a=sc.nextByte();
    //   System.out.println("Byte formate is"+a);


    sc.useRadix(8);
    int a=sc.nextInt();
    System.out.println(a);
  }
}
