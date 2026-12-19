package ThreeConditional;

public class greaterNum {
  public static void main(String[] args) {
    int x=10,y=200,z=30;

    if((x >y) &&(x>z)){
      System.out.println("X is greater");
    }
    else if(y > z){
      System.out.println("Y is greater");
    }
    else{
      System.out.println("Z is greater");
    }
  }
}
