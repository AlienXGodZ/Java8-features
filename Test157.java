import java.util.concurrent.CompletableFuture;

public class Test157 {

    public static void main(String[] args) {

        CompletableFuture<Integer> future1 =
                CompletableFuture.supplyAsync(() -> 100);

        CompletableFuture<Integer> future2 =
                CompletableFuture.supplyAsync(() -> 200);

        CompletableFuture<Void> result =
                future1.thenAcceptBoth(future2, (a, b) -> {

                    System.out.println("Total: " + (a + b));

                });

        result.join();
    }
}