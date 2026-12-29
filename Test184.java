import java.util.concurrent.locks.StampedLock;

public class Test184 {

    public static int balance = 1000;

    public static void main(String[] args){

        StampedLock lock = new StampedLock();

        long stamp = lock.readLock();

        try{

            System.out.println("Current Balance: " + balance);

            long writestamp = lock.tryConvertToWriteLock(stamp);

            if(writestamp != 0){

                stamp = writestamp;

                balance = 15000;

                System.out.println("Update Balance: " + balance);

            }else{

                System.out.println("Conversion Failed");

            }

        }finally {

            lock.unlock(stamp);

        }

    }

}
