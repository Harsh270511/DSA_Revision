package FiveArray;

public class SumOfAll {
  public static void main(String[] args) {
    int[] arr = { 3, 9, 7, 8, 12, 6, 15, 5, 4, 10 };

    int n = arr.length;
    int sum = 0;

    for (int i = 0; i < n; i++) {
      sum += arr[i];
    }
    System.out.println("Total Sum of array is: " + sum);
  }
}
