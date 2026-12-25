package NineInheritanceJava;
class TV{
  public void switchON(){
    System.out.println("TV is switch on");
  }
  public void changeChannel(){
    System.out.println("TV Channel is Change");
  }
}

class SmartTV extends TV{
  @Override
  public void switchON(){
    System.out.println("Smart TV is switch on");
  }
  @Override
  public void changeChannel(){
    System.out.println("Smart TV Channel is Change");
  }

  public void browse(){
    System.out.println("Smart TV browse");
  }
}
public class overRiding2 {
  public static void main(String[] args) {
    // TV t= new TV();
    // t.changeChannel();
    // t.switchON();

    // SmartTV stv= new SmartTV();  
    // stv.changeChannel();
    // stv.switchON();

    TV sc= new SmartTV();
    sc.changeChannel();
    sc.switchON();

  }
}
