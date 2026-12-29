import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;

public class Test174 {

    public static void main(String[] args){

        CompletableFuture<String> future = CompletableFuture.completedFuture("Allen");
        
        CompletionStage<String> result = future.minimalCompletionStage();

        result.thenApply(String :: toUpperCase).thenAccept(System.out::println);

        System.out.println(future.join());

    }

}
