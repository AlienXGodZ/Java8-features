import java.util.concurrent.CompletableFuture;

public class Test150 {

    public static void main(String[] args){

        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> 10)
                .thenApply(n -> n * 2).thenApply(n -> n + 5).thenApply(n -> n * 3);

        System.out.println(future.join());

    }

}
