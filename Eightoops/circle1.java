
package Eightoops;

class Circle {
    public double radius;

    public double area() {
        double areaOfCircle = Math.PI * radius * radius;
        return areaOfCircle;
    }

    public double paraCircle() {
        double para = 2 * Math.PI * radius;
        return para;
    }
    public double circumference(){
      return paraCircle();
    }
}

public class circle1 {
    public static void main(String[] args) {
        Circle c = new Circle();
        Circle c1=new Circle();

        c.radius = 12;
        c1.radius=10;

        System.out.println("Area of circle is: " + c.area());
        System.out.println("Perimeter of Circle is: " + c.paraCircle());
        System.out.println("circumference of circle: "+ c.circumference());

        System.out.println("Area of circle is: " + c1.area());
        System.out.println("Perimeter of Circle is: " + c1.paraCircle());
        System.out.println("circumference of circle: "+ c1.circumference());

    }
}
  