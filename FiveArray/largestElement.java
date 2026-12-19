package FiveArray;

public class largestElement {
  public static void main(String[] args) {
    int[] arr = { 3, 9, 7, 8, 12, 6, 15, 5, 4, 10 };
    int large = arr[0];
    int secLarge = 0;
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] > large) {
        secLarge=large;
        large = arr[i];
      }
      else if(arr[i] > secLarge){
        secLarge=arr[i];
      }
    }
    
    System.out.println(secLarge);
  }
}
