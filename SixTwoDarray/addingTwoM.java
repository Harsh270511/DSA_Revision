package SixTwoDarray;

public class addingTwoM {
  public static void main(String[] args) {
    int [][]arr1={{3,5,9},{7,6,2},{4,3,5}};
    int [][]arr2={{1,5,2},{6,8,4},{3,9,7}};
    int n=arr1.length;
    int m=arr1[0].length;
    int[][]arr3= new int[n][m];

    for(int i=0; i<arr1.length;i++){
      for(int j=0; j<arr1[i].length;j++){

        arr3[i][j]=arr1[i][j]+ arr2[i][j];
      }
    }

    for(int i[]: arr3){
      for(int y: i){
        System.out.print(y+" ");
      }
      System.out.println();
    }
  }
}
