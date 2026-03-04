package module1;

import java.util.Scanner;

public class question5b {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter 1st no.: ");
        int a= sc.nextInt();
        System.out.println("enter 2nd no.: ");
        int b= sc.nextInt();
        int c=a; a=b; b=c;
        System.out.println("after swapping "+a+" "+b);
    }
}
