package FiveArray;

public class Rrotation {
  public static void main(String[] args) {
    int[] arr = { 3, 9, 7, 8, 12, 6, 15, 5, 4, 10 };

    for (int i : arr) {
      System.out.print(i + " ");
    }
    System.out.println(" ");

    int temp = arr[arr.length - 1];

    for (int i = arr.length - 1; i > 0; i--) {
      arr[i] = arr[i - 1];
    }
    arr[0] = temp;

    for (int i : arr) {
      System.out.print(i + " ");
    }
  }
}
