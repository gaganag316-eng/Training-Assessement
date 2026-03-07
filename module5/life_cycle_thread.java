package module5;
class LifeCycle extends Thread {
    public void run() {
        System.out.println("Thread is running");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {}
        System.out.println("Thread resumed after sleep");
    }
}
public class life_cycle_thread {
    public static void main(String[] args) throws InterruptedException {
        MyThread t1 = new MyThread();
        System.out.println("State after creation: " + t1.getState());
        t1.start();
        System.out.println("State after start(): " + t1.getState());
        Thread.sleep(500);
        System.out.println("State during execution: " + t1.getState());
    }
}
