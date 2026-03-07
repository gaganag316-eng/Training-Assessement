package module4;

import java.util.Scanner;

public class StringBuilder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String: ");
        String input = sc.nextLine();
        java.lang.StringBuilder sb = new java.lang.StringBuilder(input);
        sb.append(" Java");
        sb.append(" World");
        System.out.println(sb);
    }
}
