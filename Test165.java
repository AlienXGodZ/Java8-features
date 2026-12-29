import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

public class Test165 {

    public static void main(String[] args) {

        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> 100);

        CompletableFuture<Integer> result = future.whenComplete((value, exception) -> {

            System.out.println("Task Completed");

            System.out.println("Value: " + value);

            System.out.println("Exception: " + exception);

        });

        System.out.println("Final Result: " + result.join());


        CompletableFuture<Integer> future1 =
                CompletableFuture.supplyAsync(() -> {

                    throw new RuntimeException("Database Error");

                });

        CompletableFuture<Integer> result1 =
                future1.whenComplete((value, exception) -> {

                    if (exception != null) {
                        System.out.println("Something went wrong!");
                        System.out.println(exception.getMessage());
                    }
                });

        try {
            System.out.println(result1.join());
        } catch (CompletionException e) {
            System.out.println("Future failed");
        }




        CompletableFuture<Integer> future2 =
                CompletableFuture.supplyAsync(() -> { throw new RuntimeException("DataBase Error");});

        CompletableFuture<Integer> result2 =
                future2.whenComplete((value, exception) -> {

                    System.out.println("Value: " + value);

                    System.out.println("Completed!");
                });

        System.out.println("Final: " + result2.join());

    }

}
