import java.util.concurrent.CompletableFuture;

public class Test173 {

    public static void main(String[] args){

        CompletableFuture<String> future = CompletableFuture.completedFuture("Java");

        future.complete("Rust");
        System.out.println(future.join());

        future.obtrudeValue("Python");

        System.out.println(future.join());



        CompletableFuture<String> future1 =
                CompletableFuture.completedFuture("Java");

        System.out.println(future1.join());

        future1.obtrudeException(
                new RuntimeException("Something went wrong")
        );

        try {
            System.out.println(future1.join());
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }


        CompletableFuture<String> future3 = CompletableFuture.completedFuture("Java");

        CompletableFuture<String> result = future3.copy();

        System.out.println(future3.join());

        System.out.println(result.join());

    }

}
