package Eightoops;

class rectangle {

  private double length;
  private double breadth;

  //getter and setter metthods
  public double getLength(){
    return length;
  }

  public double getBreadth(){
    return breadth;
  }

  public void setLength(int l){
    if(l>0){
      length=l;
    }else{
      length=0;
    }
  }

  public void setBreadth(int b){
    if(b >0){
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
public class dataHiding {

  public static void main(String[] args) {
    rectangle r= new rectangle();
    //setter methods
    r.setBreadth(10);
    r.setLength(5);

    System.out.println("Area of rectangle: "+ r.area());
    System.out.println("Parameter of rectangle: "+ r.parameter());
    System.out.println("isSquare or not: "+ r.isSquare());

    //getter methods
    System.out.println("length: "+ r.getLength());
    System.out.println("Breadth: "+ r.getBreadth());
  }
}
