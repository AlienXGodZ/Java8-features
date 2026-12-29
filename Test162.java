import java.util.concurrent.CompletableFuture;

public class Test162 {

    public static void main(String[] args) {

        CompletableFuture<Integer> future =
                CompletableFuture.supplyAsync(() -> {

                    System.out.println("Calculating...");

                    int result = 10 / 0;

                    return result;
                });

        CompletableFuture<Integer> handled =
                future.exceptionally(exception -> {

                    System.out.println("Error occurred!");

                    return 0;
                });

        System.out.println("Final result: " + handled.join());
    }
}