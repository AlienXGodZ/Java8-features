import java.util.concurrent.CompletableFuture;

public class Test148 {

    public static void main(String[] args){

        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() ->{

            return 100;

        });

       CompletableFuture<Integer> result = future.thenApply(number ->{

           return number * 2;

       });

        System.out.println(result.join());

    }

}
