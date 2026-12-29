import java.util.concurrent.locks.StampedLock;

class bankaccount{

    private int balance = 10000;

    private final StampedLock lock = new StampedLock();

    public int getBalance() {

        long stamp = lock.tryOptimisticRead();

        int currentbalance = balance;

        if(!lock.validate(stamp)) {

            stamp = lock.readLock();

            try {

                currentbalance = balance;

            } finally {

                lock.unlock(stamp);

            }

        }

        return currentbalance;

    }

    public void deposit(int amount){

        long stamp = lock.writeLock();

        try{

            balance += amount;
            System.out.println(Thread.currentThread().getName()+ "Deposited: " + balance);

        }finally {

            lock.unlock(stamp);

        }

    }

}

public class Test185 {

    public static void main(String[] args){

        bankaccount account = new bankaccount();

        Thread t1 = new Thread(() -> {

            System.out.println("Thread 1 Balance: " + account.getBalance());

        },"Reader1");

        Thread t2 = new Thread(() -> {

            account.deposit(1500);

        },"Writer2");

        Thread t3 = new Thread(() -> {

            System.out.println("Thread3 Balance: " + account.getBalance());

        });

        t1.start();
        t2.start();
        t3.start();


    }

}