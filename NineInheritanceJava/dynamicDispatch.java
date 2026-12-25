package NineInheritanceJava;

class Super {
  public void meth1() {
    System.out.println("This is meth 1");
  }

  public void meth2() {
    System.out.println("This is meth 2");
  }
}

class sub extends Super {
  @Override
  public void meth2() {
    System.out.println("This is meth 2");
  }

  public void meth3() {
    System.out.println("This is meth 3");
  }
}

public class dynamicDispatch {
  public static void main(String[] args) {
    // Super sc = new sub();
    Super sc= new Super();

    //sub sb= new Super(); this is not allowed that sub class will reference the super class object
    sc.meth1();
    sc.meth2();
    // sc.meth3(); this cann't call because meth3 methods not in reference which is
    // Super class
  }
}
