import java.util.concurrent.CompletableFuture;

public class Test161 {

    public static void main(String[] args) {

        CompletableFuture<Void> task1 =
                CompletableFuture.runAsync(() -> {

                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                    System.out.println("Task 1 completed");

                });

        CompletableFuture<Void> task2 =
                CompletableFuture.runAsync(() -> {

                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                    System.out.println("Task 2 completed");

                });

        CompletableFuture<Void> result =
                task1.runAfterEither(task2, () -> {

                    System.out.println("Next task started");

                });

        result.join();


        CompletableFuture<Void> serverA =
                CompletableFuture.runAsync(() -> {
                    System.out.println("Server A checked");
                });

        CompletableFuture<Void> serverB =
                CompletableFuture.runAsync(() -> {
                    System.out.println("Server B checked");
                });

        CompletableFuture<Void> notification =
                serverA.runAfterEither(serverB, () -> {
                    System.out.println("A server check completed");
                });

        notification.join();


    }
}