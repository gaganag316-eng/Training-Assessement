package module3;

//import day3.square;

import java.util.Scanner;

public class question1 {
    static int squ(int n) {
        int squ =n*n;
        return squ;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number: ");
        int n= sc.nextInt();
        int res=squ(n);
        System.out.println(res);
    }

}
