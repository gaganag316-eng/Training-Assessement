package module4;

public class GarbageCollection {
    public static void main(String[] args) {
        GarbageCollection r = new GarbageCollection();
        r = null;
        System.gc();
        System.out.println("Garbage Collected");
    }
}
