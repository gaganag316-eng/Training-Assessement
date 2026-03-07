package module4;
final class Demo {
    void show() {
        System.out.println("Final class can't be inherited");
    }
}
public class FinalClass {
    public static void main(String[] args) {
        Demo d = new Demo();
        d.show();
    }
}
