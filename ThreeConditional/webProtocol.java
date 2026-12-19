package ThreeConditional;
public class webProtocol {
  public static void main(String[] args) {
    String str = "https://www.google.com";
    int idx = str.indexOf(":");
    String protocol = str.substring(0, idx);
    System.out.println("protocol of the website is: " + protocol);

    int lidx = str.lastIndexOf(".");
    String webT = str.substring(lidx + 1);
    System.out.println("Type of website is: " + webT);

    int day=10;

    
  }
}
