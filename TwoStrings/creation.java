package TwoStrings;

public class creation {
  public static void main(String[] args) {
    char ch[] ={'a','b','c','d','e','f'};
    String str=new String(ch);
    System.out.println(str);

    byte b[]= {66,67,68,69,70};
    String s=new String(b,1,2);
    System.out.println(s);

    String str1= new String("Java");
    System.out.println(str1);

    String s2="Java";
    String s3="Java";

    System.out.println(s2==s3);
    System.out.println(s2==str1);
    System.out.println(s2.equals(str1));
  }
}
