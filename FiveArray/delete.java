package FiveArray;

public class delete {
  public static void main(String[] args) {
    int[] nums = new int[10];
    int n = 6;
    int index = 2;
    nums[0] = 5;
    nums[1] = 9;
    nums[2] = 6;
    nums[3] = 10;
    nums[4] = 12;
    nums[5] = 7;

    for (int i = index; i < n; i++) {
      nums[i] = nums[i + 1];
    }
    for (int num : nums) {
      System.out.print(num + " ");
    }
  }
}
