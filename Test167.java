import java.util.concurrent.*;

public class Test167 {

    public static void main(String[] args) {

        CompletableFuture<Integer> f1 =
                CompletableFuture.supplyAsync(() -> {
                    sleep(3000);
                    System.out.println("Task 1 completed");
                    return 100;
                });

        CompletableFuture<Integer> f2 =
                CompletableFuture.supplyAsync(() -> {
                    sleep(1000);
                    System.out.println("Task 2 completed");
                    return 200;
                });

        CompletableFuture<Integer> f3 =
                CompletableFuture.supplyAsync(() -> {
                    sleep(2000);
                    System.out.println("Task 3 completed");
                    return 300;
                });

        CompletableFuture<Object> result =
                CompletableFuture.anyOf(f1, f2, f3);

        System.out.println("Winner: " + result.join());
    }

    static void sleep(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }
}