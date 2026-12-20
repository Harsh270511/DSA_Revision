package Eightoops;

class cylinder1{
  //properties
  private double radius;
  private double height;

  //non-parameterized constructor
  public cylinder1(){
    radius=1;
    height=1;
  }
  //parameterized constructor
  public cylinder1(double r,double h){
    setRadius(r);
    setHeight(h);
  }
  public double getRadius(){
    return radius;
  }
  public double getHeight(){
    return height;
  }
  public void setRadius(double r){
    if(r >=0){
      radius=r;
    }else{
      radius=0;
    }
  }
  public void setHeight(double h){
    if(h>=0){
      height=h;
    }
    else{
      height=0;
    }
  }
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

public class constructorCylinde {
  public static void main(String[] args) {
    cylinder1 c= new cylinder1(12,2);
    System.out.println("Total surface area: "+ c.totalSurfaceArea());
  }
}
