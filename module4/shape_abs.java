package module4;
abstract class Shape{
    abstract void display();
    void radius(){
        System.out.println("Radius of Circle");
    }
}
class circle extends Shape {
    void display(){
        System.out.println("Drawing the circle ");
    }
}
public class shape_abs {
    public static void main(String[] args) {
        Shape s=new circle();
        s.display();
        s.radius();
    }
}
