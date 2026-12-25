package NineInheritanceJava;

class Account1{
  private String accno;
  private String name;
  private String address;
  private String phno;
  private String dob;
  private long amt;

  public Account1(String ac,String n,String add, String phn, String d){
    accno=ac;
    name=n;
    address=add;
    phno=phn;
    dob=d;
    amt=0;
  }
  public Account1(String ac,String n,String add, String phn, String d,long amtt){
    accno=ac;
    name=n;
    address=add;
    phno=phn;
    dob=d;
    amt=amtt;
  }
  public String getAccNo(){
    return accno;
  }
  public String getName(){
    return name;
  }
  public String getAddress(){
    return address;
  }
  public String getPhno(){
    return phno;
  }
  public String getDob(){
    return dob;
  }
  public long getBalance(){
    return amt;
  }
  public void setAddress(String add){
    address=add;
  }
  public void setPhone(String phn){
    this.phno=phn;
  }
}


public class account {
  public static void main(String[] args) {
    
  }
}
