import java.util.concurrent.locks.StampedLock;

public class Test182 {

    public static int balance = 10000;

    public static void main(String[] args){

        StampedLock lock = new StampedLock();

        long stamp = lock.tryOptimisticRead();

        int currentbalance = balance;

        boolean valid = lock.validate(stamp);



        if(valid){

            System.out.println("Balance: " + currentbalance);
            System.out.println("Reading is Valid");

        }else{

            System.out.println("Reading is Invalid");

        }


    }

}
