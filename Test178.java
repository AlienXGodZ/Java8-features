import java.util.concurrent.CompletableFuture;

public class Test178 {

    public static void main(String[] args){

        CompletableFuture<String> future = CompletableFuture.completedFuture("JAva");

        System.out.println(future.toString());

        CompletableFuture<String> future1 = new CompletableFuture<>();

        System.out.println(future1.toString());

    }

}
