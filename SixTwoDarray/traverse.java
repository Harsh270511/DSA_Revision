package SixTwoDarray;

public class traverse {
  public static void main(String[] args) {
    int[][] arr = { { 1, 2, 3, 4 }, { 5, 6, 7, 8 }, { 9, 10, 11, 12 } };

    //here E is 1-D array and F is 2-D array
    int[] E,F[];
    E= new int[23];
    F= new int[12][2];

    //some methods to declare 2-d array
    int []p[]= new int[2][2];
    int[] o[]=new int[2][];
    int ar[][]= new int[1][];

    for (int i = 0; i < arr.length; i++) {
      for (int j = 0; j < arr[i].length; j++) {
        System.out.format("%4d",arr[i][j]," ");
      }
      System.out.println();
    }
  }
}
