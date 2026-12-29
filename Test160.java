import java.util.concurrent.CompletableFuture;

public class Test160 {

    public static void main(String[] args) {

        CompletableFuture<Void> task1 =
                CompletableFuture.runAsync(() -> {

                    System.out.println("Task 1 completed");

                });

        CompletableFuture<Void> task2 =
                CompletableFuture.runAsync(() -> {

                    System.out.println("Task 2 completed");

                });

        CompletableFuture<Void> result =
                task1.runAfterBoth(task2, () -> {

                    System.out.println("Both tasks completed");

                });

        result.join();



        CompletableFuture<Void> payment =
                CompletableFuture.runAsync(() -> {

                    System.out.println("Payment verified");

                });

        CompletableFuture<Void> product =
                CompletableFuture.runAsync(() -> {

                    System.out.println("Product verified");

                });

        CompletableFuture<Void> invoice =
                payment.runAfterBoth(product, () -> {

                    System.out.println("Generating invoice");

                });

        invoice.join();


    }
}