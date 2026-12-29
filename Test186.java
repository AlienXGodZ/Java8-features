import java.util.concurrent.atomic.LongAdder;

public class Test186 {

    public static int count;

    public static LongAdder count1 = new LongAdder();

    public static void main(String[] args)throws InterruptedException {

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                count++;
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                count++;
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(count);

        // using this LongAdder to avoid Race Condition.



        Thread t12 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                count1.add(1);
            }
        });

        Thread t22 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                count1.add(1);
            }
        });

        t12.start();
        t22.start();

        t12.join();
        t22.join();

        System.out.println(count1);



        LongAdder count2 = new LongAdder();

        count2.add(10);
        count2.add(20);
        count2.add(30);
        count2.add(-3);

        System.out.println(count2);


        LongAdder count3 = new LongAdder();

        count3.increment();
        count3.increment();
        count3.increment();
        count3.increment();

        System.out.println(count3);

        count3.add(10);
        count3.decrement();
        count3.decrement();
        count3.decrement();
        count3.decrement();

        System.out.println(count3);



        LongAdder count = new LongAdder();

        count.add(10);
        count.increment();
        count.add(5);

        long result = count.sum();

        System.out.println(result);




        LongAdder count1 = new LongAdder();

        count1.add(100);
        count1.increment();

        System.out.println("Before reset: " + count1.sum());

        count1.reset();

        System.out.println("After reset: " + count1.sum());


    }

}
