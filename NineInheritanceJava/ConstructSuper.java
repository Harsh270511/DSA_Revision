package NineInheritanceJava;

class parent {
    parent() {
        System.out.println("Non para parent Constructor");
    }

    parent(int x) {
        System.out.println("Para parent Constructor");
    }
}

class child extends parent {
    child() {
        super(10);
        System.out.println("non para child Constructor");
    }

    child(int y) {
        super(20);
        System.out.println("para child Constructor");
    }
    child(int x, int y){
        //this super() will helps to call the parameterized constructor
        super(x);
        System.out.println("2 Params of child Constructor");
    }

}

public class ConstructSuper {
    public static void main(String[] args) {
        child c = new child(20,12);
    }
}