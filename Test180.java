import java.util.concurrent.*;

public class Test180 {
    public static void main(String[] args) {

        ExecutorService executor =
                Executors.newFixedThreadPool(2);

        CompletableFuture<String> future =
                CompletableFuture.supplyAsync(() -> {
                    System.out.println(
                            "First: " +
                                    Thread.currentThread().getName()
                    );
                    return "java";
                }, executor);

        CompletableFuture<String> result =
                future.thenApplyAsync(value -> {
                    System.out.println(
                            "Second: " +
                                    Thread.currentThread().getName()
                    );
                    return value.toUpperCase();
                }, executor);

        System.out.println("Result: " + result.join());

        executor.shutdown();
    }
}