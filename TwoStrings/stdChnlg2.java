package TwoStrings;

public class stdChnlg2 {
  public static void main(String[] args) {
    String str1 = "111111111010100011101";
    System.out.println(str1.matches("[01]+"));

    String str2 = "1231AB90";
    System.out.println(str2.matches("[0-9 A-F a-f]+"));

    String str3 = "12/11/2027";
    System.out.println(str3.matches("[0-3][0-9][/][0-1][0-9][/][0-9]{4}"));
  }

}
