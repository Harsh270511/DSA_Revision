
package TwoStrings;
public class stdChlng3 {
  public static void main(String[] args) {
    String str1 = "a!B@c#1$2%3";
    System.out.println(str1.replaceAll("[\\W]", ""));

    String str2 = "      welcome   harsh  qhweh     asddbd    ";
    str2=str2.replaceAll("[\\s]+", " ").trim();
    String[] words=str2.split("\\s");
    System.out.println(words.length);

  }
}
