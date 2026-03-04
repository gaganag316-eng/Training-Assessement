package module2;

import java.util.Scanner;

public class question5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number: ");
        int n=sc.nextInt();
        for(int i=1; i<=10;i++){
            int p=n*i;
            System.out.println(n+"x"+i+"="+p);
        }
    }
}
