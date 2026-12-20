package Eightoops;

class Rectangle{
  private double length;
  private double breadth;

  //Non-Parameterized Constructor
  public Rectangle(){
    length=1;
    breadth=1;
  }
   //Parameterized Constructor
  public Rectangle(double l, double b){
    setLength(l);
    setBreadth(b);
  } 
  public Rectangle(double s){
    setBreadth(s);
    setLength(s);
  }
  //getter and setter metthods
  public double getLength(){
    return length;
  }

  public double getBreadth(){
    return breadth;
  }

  public void setLength(double l){
    if(l>=0){
      length=l;
    }else{
      length=0;
    }
  }

  public void setBreadth(double b){
    if(b >=0){
      breadth=b;
    }else{
      breadth=0;
    }
  }

  public double area(){
    return getLength()*getBreadth();
  }
  public double parameter(){
    
    return 2*(length+breadth);

  }
  public boolean isSquare(){
    if(length==breadth){
      return true;
    }
    return false;
  }
}
public class constructorRect {
  public static void main(String[] args) {
    Rectangle r= new Rectangle(10,3);
    System.out.println("Area: "+r.area());
  }
}
