package FiveArray;

public class SizeIncreaseArr {
  public static void main(String[] args) {
    int[] arr = { 1, 4, 63, 2, 52 };
    System.out.println(arr.length);
    int[] nums = new int[arr.length * 2];

    for (int i = 0; i < arr.length; i++) {
      nums[i] = arr[i];
    }
    arr = nums;
    System.out.println(arr.length);
  }
}
