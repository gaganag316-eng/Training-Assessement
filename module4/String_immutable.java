package module4;

import java.util.Scanner;

public class String_immutable {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string: " );
        String str= sc.nextLine();
        System.out.println("Original String: "+str);
        str.concat(" World");
        System.out.println("After Concatenating: "+str);
        String newStr=str.concat(" World");
        System.out.println("New String: "+newStr);
    }
}
