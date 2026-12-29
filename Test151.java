import java.util.concurrent.CompletableFuture;

public class Test151 {

    public static void main(String[] args){

        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> {

            return 1001;

        });

        CompletableFuture<Void> result = future.thenAccept((number) -> {

            System.out.println("Get Number: " + number);

        });


        System.out.println(future.join());

        result.join();

    }

}
