package TwoStrings;
public class RegExp {
  public static void main(String[] args) {
    // String str1 = "/";
    // System.out.println(str1.matches("."));

    // String s2 = "d";
    // System.out.println(s2.matches("[abc]"));

    // String s3 = "ae9";
    // System.out.println(s3.matches("[abc][xyz][0-9]"));

    // String s4 = "d";
    // System.out.println(s4.matches("[^abc]"));

    // String s5 = "9";
    // System.out.println(s5.matches("[a-z 1-7]"));

    // String s6 = "a";
    // System.out.println(s6.matches("[a|b]"));

    // String s7 = "f";
    // System.out.println(s7.matches("[av]"));

    // String s8 = "9";
    // System.out.println(s8.matches("\\D"));

    String s9 = "d1mdjdbq1 owcwnwpw";
    System.out.println(s9.matches(".*"));
    System.out.println(s9.matches("[a-z]*"));

    String mail = "harsh@gmail.com";
    System.out.println(mail.matches(".*@gmail.*"));
  }
}
