package module1;

import java.util.Scanner;

public class question2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first number ");
        int a= sc.nextInt();
        System.out.println("Enter second number ");
        int b= sc.nextInt();

        int c=a+b; int d=a-b; int e=a*b; int f=a/b;
        System.out.println("Sum= "+c);
        System.out.println("difference= "+d);
        System.out.println("product= "+e);
        System.out.println("Quotient= "+f);
    }
}
