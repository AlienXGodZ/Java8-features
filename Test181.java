
import java.util.concurrent.locks.StampedLock;

public class Test181 {

    public static int count = 10;

    public static void main(String[] args) {

        StampedLock lock = new StampedLock();

        long stamp = lock.readLock();

        try{

            System.out.println("Reading data..");
            System.out.println("Read Operation Completed");

        }finally {
            lock.unlock(stamp);
        }



        long stamp1 = lock.writeLock();

        try {
            count++;

            System.out.println("Updated Count: " + count);
        }finally {
            lock.unlock(stamp1);
        }

    }
}
