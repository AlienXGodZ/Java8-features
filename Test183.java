
import java.util.concurrent.locks.StampedLock;

public class Test183 {

    private static int balance = 10000;

    public static void main(String[] args) {

        StampedLock lock = new StampedLock();

        long stamp = lock.tryOptimisticRead();

        int currentBalance = balance;

        if (!lock.validate(stamp)) {

            stamp = lock.readLock();

            try {
                currentBalance = balance;
            }
            finally {
                lock.unlockRead(stamp);
            }
        }

        System.out.println("Balance: " + currentBalance);
    }
}
