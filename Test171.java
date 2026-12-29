import java.util.concurrent.CompletableFuture;

public class Test171 {

    public static void main(String[] args){


        CompletableFuture<String> future =
                new CompletableFuture<>();

        boolean first = future.completeExceptionally(
                new RuntimeException("Failed")
        );

        boolean second = future.complete("Java");

        System.out.println(first);
        System.out.println(second);

        System.out.println(future.isCompletedExceptionally());


        CompletableFuture<Integer> future1 = new CompletableFuture<>();

        boolean result = future1.cancel(true);

        System.out.println(result);

        System.out.println(future1.isDone());

        System.out.println(future1.isCancelled());




        CompletableFuture<Integer> future2 =
                CompletableFuture.completedFuture(100);

        boolean result2 = future.cancel(true);

        System.out.println(result2);

        System.out.println(future2.join());

    }

}
