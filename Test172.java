import java.util.concurrent.CompletableFuture;

public class Test172 {
    public static void main(String[] args) {

        CompletableFuture<String> future =
                new CompletableFuture<>();

        System.out.println(future.isDone());

        CompletableFuture<String> future1 = CompletableFuture.completedFuture("Allen");

        System.out.println(future1.isDone());



        CompletableFuture<String> future3 = CompletableFuture.completedFuture("Joan");

        System.out.println(future3.isCompletedExceptionally());

        CompletableFuture<String> future4 = new CompletableFuture<>();

        future4.completeExceptionally(new RuntimeException("Error"));

        System.out.println(future4.isCompletedExceptionally());

    }
}