package SevenMethod;

public class basicSyntax {
  int max(int a, int b) {
    if (a > b) {
      return a;
    }
    return b;
  }

  public static void main(String[] args) {
    int a = 10, b = 43, c;
    basicSyntax obj = new basicSyntax();
    c=obj.max(a, b);
    System.out.println(c);
  }
}
