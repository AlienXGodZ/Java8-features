import java.util.Comparator;
import java.util.concurrent.CompletableFuture;

public class Test158 {

    public static void main(String[] args){

        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() ->{

            try{

                Thread.sleep(3000);

            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            return 100;

        });


        CompletableFuture<Integer> future1 = CompletableFuture.supplyAsync(() ->{

            try{

                Thread.sleep(1000);

            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            return 200;

        });

        CompletableFuture<Integer> result = future.applyToEither(future1,(number) -> {

            return number * 2;

        });

        System.out.println(result.join());



        CompletableFuture<String> serverA =
                CompletableFuture.supplyAsync(() -> "Response from A");

        CompletableFuture<String> serverB =
                CompletableFuture.supplyAsync(() -> "Response from B");

        CompletableFuture<String> result1 =
                serverA.applyToEither(serverB, response ->
                        response.toUpperCase());

        System.out.println(result1.join());

    }


}
