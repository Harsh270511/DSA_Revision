package SevenMethod;

public class changeArr {
  static void change(int[] arr, int index, int value) {
    arr[index] = value;
  }

  //The primitive data type value will not going to be updated  in the main function 
  static void update(int x, int value){
    x=value;
  }
  public static void main(String[] args) {
    int[] arr = { 2, 4, 5, 6, 7, 34 };
    change(arr, 3, 111);

    for (int x : arr) {
      System.out.print(x + " ");
    }
    System.out.println();
    int x=99;
    update(x, 100);
    System.out.println("primitive data type value is: "+ x);
  }
}
