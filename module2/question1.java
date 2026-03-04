package module2;

import java.util.Scanner;

public class question1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number: ");
        int a= sc.nextInt();
        if (a%2==0){
            System.out.println("Even");
        }
        else {
            System.out.println("Odd");
        }
    }
}
