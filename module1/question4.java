package module1;

import java.util.Scanner;

public class question4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter temp in celcius: ");
        float c=sc.nextFloat();

        float f=(c*9/5)+32;
        System.out.println("Temp in Fahrenheit: "+f);
    }
}
