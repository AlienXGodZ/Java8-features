import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

public class Test170 {

    public static void main(String[] args){

        CompletableFuture<Integer> future = new CompletableFuture<>();

        boolean result = future.completeExceptionally(new RuntimeException("DataBase error"));

        System.out.println(result);

        try {
            System.out.println(future.join());
        }catch (CompletionException e){
            System.out.println("Error" + e.getCause().getMessage());
        }

    }

}
