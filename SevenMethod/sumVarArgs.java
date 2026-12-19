package SevenMethod;

public class sumVarArgs {
  static int sum(int ...arr){
    int sum=0;
    for(int i=0; i<arr.length;i++){
      sum +=arr[i];
    }
    return sum;
  }
  public static void main(String ...args) {
    System.out.print(sum(12,23,34,45,1));
  }
}
