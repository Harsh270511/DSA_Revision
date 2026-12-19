package FiveArray;

public class reverseCopy {
  public static void main(String[] args) {
    int[] arr = { 3, 9, 7, 8, 12, 6, 15, 5, 4, 10 };
    int[] nums = new int[arr.length];
    int idx = 0;
    for (int i = arr.length - 1; i >= 0; i--) {
      nums[idx++] = arr[i];
    }

    for (int num : nums) {
      System.out.print(num + " ");
    }
    System.out.println();

    for (int num : arr) {
      System.out.print(num + " ");
    }
  }
}
