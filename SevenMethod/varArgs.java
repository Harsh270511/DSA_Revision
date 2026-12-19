package SevenMethod;

public class varArgs {
  static void show(int... A) {

    for (int i : A) {
      System.out.print(i + " ");
    }
  }

  static void showList(int start, String... s) {
    for (int i = 0; i < s.length; i++) {
      System.out.println(start + ". " + s[i]);
      start++;
    }
  }

  // public static void main(String []args) {
    
  // }

  public static void main(String... args) {
    showList(5, "Harsh", "Yash", "Ayush", "Abhay", "Arun");
  }
  // public static void main(String[] args) {
  //   show(12, 34, 44, 22, 43, 22, 55);
  //   System.out.println();
  //   show(new int[] { 1, 2, 3, 4, 5, 6, 7, 8, 9 });
  //   System.out.println();

  //   showList(5, "Harsh", "Yash", "Ayush", "Abhay", "Arun");
  // }
}
