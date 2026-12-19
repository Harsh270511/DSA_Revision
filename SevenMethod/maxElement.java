package SevenMethod;

public class maxElement {
  static int maxElement1(int[] arr){
    int largest=arr[0];

    for(int i=0; i<arr.length; i++){
      if(arr[i] > largest ){
        largest=arr[i];
      }
    }
    return largest;
  }
  public static void main(String[] args) {
    int[] arr={2,4,5,87,34,12,5,4};
    System.out.println(maxElement1(arr));
  }
}
