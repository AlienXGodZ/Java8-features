import java.util.concurrent.CompletableFuture;

public class Test159 {

    public static void main(String[] args) {

        CompletableFuture<Integer> future1 =
                CompletableFuture.supplyAsync(() -> {

                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                    return 100;
                });

        CompletableFuture<Integer> future2 =
                CompletableFuture.supplyAsync(() -> {

                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                    return 200;
                });

        CompletableFuture<Void> result =
                future1.acceptEither(future2, number -> {

                    System.out.println("First result: " + number);

                });

        result.join();

        CompletableFuture<String> server1 =
                CompletableFuture.supplyAsync(() -> "Server 1 response");

        CompletableFuture<String> server2 =
                CompletableFuture.supplyAsync(() -> "Server 2 response");

        CompletableFuture<Void> result1 =
                server1.acceptEither(server2, response -> {

                    System.out.println("Displaying: " + response);

                });

        result1.join();



    }
}