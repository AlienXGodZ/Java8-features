import java.util.concurrent.*;

public class Test179 {
    public static void main(String[] args) {

        Executor executor = Executors.newFixedThreadPool(2);

        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> {

            System.out.println("Thread :" + Thread.currentThread().getName());

            return 100;

        },executor);

        System.out.println(future.join());

    }
}