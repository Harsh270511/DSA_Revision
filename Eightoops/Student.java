package Eightoops;

class StudentData {
  public int rollNo;
  public String name;
  public String course;
  public int m1, m2, m3;

  public double total() {
    double sum = m1 + m2 + m3;
    return sum;
  }

  public double avgMarks() {
    double tmarks = total();
    return tmarks / 3;
  }

  public String grade() {
    if (avgMarks() > 75) {
      return "A";
    }
    return "B";
  }
  public String toString(){
    return "\nRoll No: "+rollNo+"\n"+"Name: "+name+"\n"+"Course: "+course+"\n";
  }
}

public class Student {
  public static void main(String[] args) {
    StudentData s = new StudentData();
    s.rollNo = 12;
    s.name = "Harsh";
    s.course = "B.tech";
    s.m1 = 50;
    s.m2 = 60;
    s.m3 = 90;

    System.out.println("Total marks: " + s.total());
    System.out.printf("Average Marks: %.2f \n", s.avgMarks());
    System.out.println("Grade: " + s.grade());
    System.out.println("details of Student: "+s);

  }
}
