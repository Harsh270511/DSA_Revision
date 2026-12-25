package NineInheritanceJava;

class Super {
  public void display() {
    System.out.println("super class display");
  }
}

class subClass extends Super {
  // @Override
  public void display() {
    System.out.println("Sub class display");
  }
}

public class overRiding {
  public static void main(String[] args) {
    // Super sup = new Super();
    // sup.display();

    // subClass sub = new subClass();
    // sub.display();

    Super sub = new subClass();
    sub.display();

  }
}
