import java.util.concurrent.CompletableFuture;

public class Test164 {

    public static void main(String[] args){

        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> 100);

        CompletableFuture<Integer> result = future.exceptionally(exception -> {

            System.out.println("Exception occures");

            return 0;

        });

        System.out.println(result.join());






        CompletableFuture<Integer> future1=
                CompletableFuture.supplyAsync(() -> {

                    throw new RuntimeException("Database Error");

                });

        CompletableFuture<Integer> result1 =
                future1.exceptionally(exception -> {

                    System.out.println("Error: " + exception.getMessage());

                    return 0;
                });

        System.out.println(result1.join());











    }

}
