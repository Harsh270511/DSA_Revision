package NineInheritanceJava;

class Super {
  public void display() {
    System.out.println("Super display");
  }
}

class sub extends Super {
  public void display() {
    System.out.println("Sub class display");
  }
}

public class polymorphismOverride {
  public static void main(String[] args) {
    // Super c = new Super();
    // c.display();

    Super sb = new sub();
    sb.display();
  }
}
