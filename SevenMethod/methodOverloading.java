package SevenMethod;

public class methodOverloading {
  static int max(int a, int b) {
    return a > b ? a : b;
  }

  static float max(float a, float b) {
    return a > b ? a : b;
  }

  static int max(int a, int b, int c) {
    return a > b && a > c ? a : (b > c ? a : c);
  }

  public static void main(String[] args) {
    //byte datatype will only work with the byte will not work with int or something else
      
    int a = 12, b = 34, c = 3;
    float x = 23f, y = 21f;
    System.out.println(max(a, b));
    System.out.println(max(a, b, c));
    System.out.println(max(a, b));//float will work with int datatype
    System.out.println(max(x, y));//float will work with float datatype

  }
}
