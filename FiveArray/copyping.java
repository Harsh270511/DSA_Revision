package FiveArray;

public class copyping {
  public static void main(String[] args) {
    int[] arr = { 3, 9, 7, 8, 12, 6, 15, 5, 4, 10 };
    int[] nums = new int[arr.length];

    for (int i = 0; i < arr.length; i++) {
      nums[i] = arr[i];
    }

    for (int num : nums) {
      System.out.print(num + " ");
    }
    System.out.println(" ");
    for (int num : arr) {
      System.out.print(num + " ");
    }
  }
}
