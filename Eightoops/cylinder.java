package Eightoops;

class cylinderClass{
  public double radius;
  public double height;

  public double lidarea(){
    return Math.PI*radius*radius;
  }
  public double circumference(){
    return 2*Math.PI*radius;
  }
  public double totalSurfaceArea(){
    double cir=circumference();
    return cir*(radius+height);
  }
  public double volume(){
    return Math.PI*radius*radius*height;
  }
}
public class cylinder {
  public static void main(String[] args) {
    cylinderClass c=new cylinderClass();
    c.radius=11.2;
    c.height=2.9;

    System.out.println("LidArea: "+ c.lidarea());
    System.out.println("circumference: "+ c.circumference());
    System.out.println("totalSurfaceArea: "+ c.totalSurfaceArea());
    System.out.println("Volume: "+ c.volume());
  }
}
