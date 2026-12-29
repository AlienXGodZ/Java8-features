import java.util.concurrent.CompletableFuture;

public class Test177 {

    public static void main(String[] args){


        CompletableFuture<String> future =
                new CompletableFuture<>();

        CompletableFuture<String> first =
                future.thenApply(String::toUpperCase);

        CompletableFuture<Integer> second =
                future.thenApply(String::length);

        CompletableFuture<Integer> third =  future.thenApply(String::length);

        System.out.println(
                future.getNumberOfDependents());

    }


}
