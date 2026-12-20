package Eightoops;


class Product{
  private double itemno;
  private String name;
  private  double price;
  private float qty;

  public Product(double i, String n){
    price=0;
    qty=1f;
  }

  public Product(double i, String n, double p, float q){
    itemno=i;
    name=n;
    price=p;
    qty=q;
  }
  //Read-only for itemno
  public double getItemNo(){
    return itemno;
  }
  //read-only for name
  public String getName(){
    return name;

  }
  
  //read and write for price
  public double getPrice(){
    return price;
  }
  public void setPrice(double p){
    price=p;
  }

  //read and write for qty
  public float getQty(){
    return qty;
  }
  public void setqty(float q){
    qty=q;
  }

  public String toString(){
    return "ItemNo: "+itemno+"\n"+"Name: "+name+"\n"+"Price: "+price+"\n"+"Qty:"+qty+"\n";
  }
}

public class proAcust {
 public static void main(String[] args) {
  Product  p= new Product(123.123,"Harsh Maurya",121.1, 5.6f);
  System.out.println("Detail of Products: "+ p);

 } 
}
