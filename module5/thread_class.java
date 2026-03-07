package module5;
class MyThread extends Thread {
    public void run(){
        System.out.println("Thread is running");
    }
}
public class thread_class {
    public static void main(String[] args) {
        MyThread t=new MyThread();
        System.out.println("State: "+t.getState());
        t.start();
        System.out.println("State: "+t.getState());
    }
}
