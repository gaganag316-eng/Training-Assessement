package module11;

public class PrintNo {
    public static void print(int n) {
        if (n == 0) return;
        System.out.print(n + " ");
        print(n - 1);
    }
    public static void main(String[] args) {
        print(9);
    }
}
