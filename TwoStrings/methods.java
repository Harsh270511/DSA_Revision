package TwoStrings;
public class methods {
  public static void main(String[] args) {
    String str = " Welcome  ";
    int l = str.length();
    System.out.println(l);

    str = str.trim();
    System.out.println(str);

    String sub = str.substring(3);
    System.out.println(sub);

    String sub1 = str.substring(3, 6);
    System.out.println(sub1);

    System.out.println("---------------------------------------------------------------------------------------------");

    String str2 = "www.stayhub.com";

    System.out.println(str2.startsWith("www"));
    System.out.println(str2.endsWith(".com"));

    char ch = str2.charAt(6);
    System.out.println(ch);
    int idx = str2.indexOf("lll");
    System.out.println(idx);

    System.out.println("---------------------------------------------------------------------------------------------");

    String s1 = "java";
    String s2 = "java";
    String s3 = new String("java");

    System.out.println(s1.equals(s2));
    System.out.println(s1 == s2);

    System.out.println(s1.equals(s3));
    System.out.println(s1 == s3);

    int val = 100;
    Integer ii = 10000;
    System.out.println(ii.getClass());
    String valStr = String.valueOf(val);
    System.out.println(valStr);
    System.out.println(valStr.getClass());

    String n1 = "I love my Country ";
    String n2 = " India";
    System.out.println(n1.concat(n2));
  }
}
