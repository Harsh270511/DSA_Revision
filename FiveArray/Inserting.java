package FiveArray;

public class Inserting {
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
    int temp = 15;

    for (int i = n; i > index; i--) {
      nums[i] = nums[i - 1];
    }
    nums[index] = temp;
    for (int i = 0; i <= n; i++) {
      System.out.print(nums[i] + " ");
    }
  }
}
