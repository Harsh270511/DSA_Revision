package Eightoops;

class Subject {
  private String subID;
  private String name;
  private int maxMarks;
  private int marksObtain;

  public Subject(String subID, String name, int maxMarks) {
    this.subID = subID;
    this.name = name;
    this.maxMarks = maxMarks;
  }

  public String getSubID() {
    return subID;
  }

  public String getName() {
    return name;
  }

  public int getMaxMarks() {
    return maxMarks;
  }

  public int getMarksObtain() {
    return marksObtain;
  }

  public void setMaxMarks(int mm) {
    maxMarks = mm;
  }

  public void setMarksObtain(int m) {
    marksObtain = m;
  }

  boolean isQualified() {
    return marksObtain >= maxMarks / 10 * 4;
  }
  public String toString(){
    return subID+ name+marksObtain;
  }
}

class constuctSubject {
  public static void main(String[] args) {
    // Array of Object
    Subject sub[] = new Subject[3];
    sub[0] = new Subject("01A01", "DSA", 100);
    sub[1] = new Subject("0111AS", "Java", 100);
    sub[2] = new Subject("991As", "NLP", 100);

    for (Subject s : sub) {
      System.out.println(s);
    }
  }
}
