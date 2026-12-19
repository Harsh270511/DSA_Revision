package SevenMethod;

public class gcd {
  //this is way 1 to find the gcd of two number
  static int gcdOfTwoNum(int n1, int n2) {

    for (int i = Math.min(n1, n2); i >= 0; i--) {
      if (n1 % i == 0 && n2 % i == 0) {
        return i;
      }
    }
    return 0;
  }

  //this is second way to find the gcd of two number

  static  int gcdMethod2(int n1, int n2){

    while(n1 !=n2){
      if(n1> n2) n1= n1-n2;
      else n2=n2-n1;
    }
    return n1;
  }
  
  public static void main(String[] args) {
    int n1 = 100, n2 = 20;
    // System.out.println(gcdOfTwoNum(n1, n2));

    System.out.println(gcdMethod2(n1, n2));

  }
}
