package NineInheritanceJava;

class Rectangle {
  int length;
  int breadth;
  int x1 = 10;

  Rectangle(int length, int breadth) {
    this.length = length;
    this.breadth = breadth;

  }
}

class Cuboid extends Rectangle {
  int height;
  int x1 = 20;

  Cuboid(int l, int b, int h) {
    super(l, b);
    height = h;
  }

  void displaykaro() {
    System.out.println(super.x1);
    System.out.println(x1);
  }
}

public class superClass {
  public static void main(String[] args) {
    Cuboid c1 = new Cuboid(5, 10, 15);
    
    c1.displaykaro();
  }
}
