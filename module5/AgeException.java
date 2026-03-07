package module5;

import java.util.Scanner;

public class AgeException {
    static void FetchElement(int age)throws ArithmeticException{
        if(age<18){
            throw new ArithmeticException("Age should be 18 or above");
        }
        else {
            System.out.println("Eligible");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter age: ");
        int age= sc.nextInt();
        try{
            FetchElement(age);
        }
        catch (ArithmeticException e){
            System.out.println("Caught Exception: "+e.getMessage());
        }
    }
}
