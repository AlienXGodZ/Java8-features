import java.util.concurrent.atomic.LongAdder;

public class Test187 {

    public static void main(String[] args)
            throws InterruptedException {

        LongAdder visitors = new LongAdder();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                visitors.increment();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                visitors.increment();
            }
        });

        Thread t3 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                visitors.increment();
            }
        });

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("Total visitors: " + visitors.sum());

    }
}