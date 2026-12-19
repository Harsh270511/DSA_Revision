package SixTwoDarray;

public class multiply2Darray {
  public static void main(String[] args) {
    int[][] arr1 = { { 3, 5, 9 }, { 7, 6, 2 }, { 4, 3, 5 } };
    int[][] arr2 = { { 1, 0,0 }, { 0,1,0}, {0,0,1} };
    int n = arr1.length;
    int m = arr1[0].length;
    int[][] arr3 = new int[n][m];

    for (int i = 0; i < arr1.length; i++) {
      for (int j = 0; j < arr1[i].length; j++) {

        for (int k = 0; k < n; k++) {
          arr3[i][j] += arr1[i][k] * arr2[k][j];
        }
      }
    }
    for (int i[] : arr3) {
      for (int y : i) {
        System.out.print(y + " ");
      }
      System.out.println();
    }
  }
}
