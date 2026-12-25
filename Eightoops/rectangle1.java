package Eightoops;

class calRectangle{
  public  double lenth;
  public  double breadth;

  public double area(){
    return lenth*breadth;
  }
  public double parameter(){
    return 2*(lenth+breadth);

  }
  public boolean isSquare(){
    if(lenth==breadth){
      return true;
    }
    return false;
  }
}
public class rectangle1 {

  public static void main(String[] args) {
    calRectangle r= new calRectangle();
    r.lenth=10;
    r.breadth=5;

    System.out.println("Area of rectangle: "+ r.area());
    System.out.println("Parameter of rectangle: "+ r.parameter());
    System.out.println("isSquare or not: "+ r.isSquare());
  }
}
