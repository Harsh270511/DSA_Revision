package SevenMethod;

public class area {
  static double area1(double radius){
    return Math.PI * radius*radius;

  }

  static double area1(double l , double b){
    return l*b;
  }
  public static void main(String[] args) {
    double l=23,b=10;
    double radius=10;
    System.out.printf("%.2f\n",area1(radius));
    System.out.println(area1(l, b));
  }
}
