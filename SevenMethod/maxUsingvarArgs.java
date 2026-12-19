package SevenMethod;

public class maxUsingvarArgs {
  static int maxElement(int... arr) {
    if(arr.length==0) return Integer.MIN_VALUE;
    int max = arr[0];

    for (int i : arr) {
      max = Math.max(i, max);
    }
    return max;
  }

  public static void main(String... args) {
    int max = maxElement(10, 20, 30, 40, 50);
    System.out.println(max);
  }
}
