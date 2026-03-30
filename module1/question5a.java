package module1;

public class question5a {
    public static void main(String[] args) {
        int a,b;
        a=10;
        b=20;
        System.out.println("before swapping "+a+" "+b);
        a=a*b;
        b=a/b;
        a=a/b;
        //without 3rd variable and arithemetic
        /*a=a^b;
        b=a^b;
        a=a^b;*/
        /*with arithemetic; a=a+b;  b=a-b;   a=a-b;*/
        System.out.println("after swapping "+a+" "+b);
    }
}
