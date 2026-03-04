package module2;

import java.util.Scanner;

public class question3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the year: ");
        int a= sc.nextInt();
        if (a%4==0){
            System.out.println("It is leap year");
        }
        else {
            System.out.println("It is not leap year");
        }
    }
}
