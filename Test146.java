import java.util.concurrent.CompletableFuture;

public class Test146 {

    public static void main(String[] args){

        CompletableFuture<String> future = CompletableFuture.supplyAsync(()->{

            return "Allen2";

        });

        String result = future.join();

        System.out.println("Allen1");

        System.out.println(result);

    }

}
