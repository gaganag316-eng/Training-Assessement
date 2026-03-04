package module3;
class stu {
    private int marks;
    public void setMarks(int m) {
        marks = m;
    }
    public int getMarks() {
        return marks;
    }
}
public class question7 {
    public static void main(String[] args) {
        stu s=new stu();
        s.setMarks(90);
        System.out.println("Marks: "+s.getMarks());
    }
}
