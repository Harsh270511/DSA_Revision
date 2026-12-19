package OneBasics;
public class printingM {
  public static void main(String[] args) {
    // int a = 10, b = 90;

    // System.out.println("sum of " + a + " and " + b + " is "+ (a+b));

    // int i = 10;
    // float f = 19.2f;
    // char ch = 'A';
    // float ee = 0.00234f;

    // System.out.printf("Hello %X %.2f %c World", i, f, ch);
    // System.out.printf("Floating f/e/g--> %f \n", f);
    // System.out.printf("Floating f/e/g--> %e \n", f);
    // System.out.printf("Floating f/e/g--> %g \n", f);
    // System.out.printf("Floating f/e/g--> %.2f \n", f);
    // System.out.printf("Floating f/e/g--> %e \n", ee);

    // String s="harsh Maurya";
    // System.out.printf("String is %s \n",s);

    int x = 10;
    float ff = 12.34f;
    String s1 = "harsh Maurya";

    System.out.printf("%1$d %1$d %1$d \n", x);
    System.out.printf("%1$d %2$f %1$d \n", x, ff);
    System.out.printf("%3$s %2$f %1$d \n", x, ff, s1);

  }
}
