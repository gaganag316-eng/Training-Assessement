package module4;
interface Vehicle{
    void start();
}
class Car implements Vehicle{
    @Override
    public void start() {
        System.out.println("Car is starting");
    }
}
public class vehicle_interface {
    public static void main(String[] args) {
        Car c=new Car();
        c.start();
    }
}
