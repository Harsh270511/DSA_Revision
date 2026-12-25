package NineInheritanceJava;

class Circle{
  public double radius;

  public double area(){
    return Math.PI*radius*radius;
  }
  public double perimeter(){
    return Math.PI*2*radius;
  }
  public double circumference(){
    return perimeter();
  }
}

class Cylinder extends Circle{
  public double height;

  public double volume(){
    return area()*height;
  }
}
public class basics {
  public static void main(String[] args) {
    // Circle c1=new Circle();
    Cylinder c2= new Cylinder();
    c2.radius=7;
    c2.height=12;
    System.out.println("volume of Cylinder: "+ c2.volume());
    System.out.println("area of Cylinder: "+ c2.area());
  }
}
