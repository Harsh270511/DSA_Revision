package TwoStrings;
public class studentChlng {
  public static void main(String[] args) {
    String str = "programmer@gmail.com";
    int idx = str.indexOf('@');
    System.out.println(idx);
    String user = str.substring(0, idx);
    System.out.println("User name: " + user);
    String domain = str.substring(idx + 1, str.length());
    System.out.println("Domain Name: " + domain);
    int j=domain.indexOf('.');
    String name = domain.substring(0,j);
    System.out.println(domain.startsWith("gmail"));
    System.out.println(name.equals("gmail"));
  }
}
