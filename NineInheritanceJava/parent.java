package NineInheritanceJava;


class ParentConstructor {
  public ParentConstructor() {
    System.out.println("Parent Constructor");
  }
}

class Child extends ParentConstructor {
  public Child() {
    System.out.println("Child Constructor");
  }
}

class GrandChild extends  Child{
  public GrandChild(){
    System.out.println("Grand child Constructor");
  }
}
public class parent {
  public static void main(String[] args) {
    // ParentConstructor p = new ParentConstructor();
    GrandChild ch = new GrandChild();

  }
}
