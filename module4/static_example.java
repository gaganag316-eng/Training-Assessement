package module4;
class Circle{
    static double pi=3.14;
    static void Area(double r){
        double ans=pi*r*r;
        System.out.println("Area of circle= "+ans);
    }
}
public class static_example {
    public static void main(String[] args) {
        Circle.Area(10);
    }
}
