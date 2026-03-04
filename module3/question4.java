package module3;
class calculator{
    void add(int a,int b) {
        System.out.println("Sum: "+(a+b));
    }
    void sub(int a,int b) {
        System.out.println("Difference: "+(a-b));
    }
}
public class question4 {
    public static void main(String[] args) {
        calculator calci=new calculator();
        calci.add(20,10);
        calci.sub(50,30);
    }
}
