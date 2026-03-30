package module3;

import java.util.Scanner;

public class question2 {
    static void check(int n){
        if(n<0){
            System.out.println("Negative number");
        }
        else if(n>0){
            System.out.println("Positive number");
        }
        else{
            System.out.println("Zero");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number: ");
        int n=sc.nextInt();
        check(n);
    }
}
