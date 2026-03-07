package module5;

import java.util.Scanner;

public class try_catch_finally {
    static void FetchElement(int n,int d)throws ArithmeticException{
        if(d==0){
            throw new ArithmeticException("Zero divisible is not possible");
        }
        else {
            System.out.println(n/d);
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter numerator: ");
        int n= sc.nextInt();

        System.out.println("Enter denominator: ");
        int d= sc.nextInt();

        try{
            FetchElement(n,d);
        }
        catch (ArithmeticException e){
            System.out.println("Caught Exception: "+e.getMessage());
        }
        finally {
            System.out.println("Program excecuted");
        }
    }
}
