import java.util.concurrent.CompletableFuture;

public class Test156 {

    public static void main(String[] args){

        CompletableFuture<Integer> future1 = CompletableFuture.supplyAsync(() -> {

            return 100;

        });

        CompletableFuture<Integer> future2 = CompletableFuture.supplyAsync(() ->{

            return 100;

        });

        CompletableFuture<Integer> result =  future1.thenCombine(future2,(a,b) -> {

            return a + b;

        });

        System.out.println(result.join());




        CompletableFuture<Integer> price =
                CompletableFuture.supplyAsync(() -> 1000);

        CompletableFuture<Integer> delivery =
                CompletableFuture.supplyAsync(() -> 50);

        CompletableFuture<Integer> total =
                price.thenCombine(delivery, (p, d) -> p + d);

        System.out.println("Total Bill: " + total.join());


    }
}
