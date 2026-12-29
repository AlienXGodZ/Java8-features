import java.util.concurrent.CompletableFuture;

public class Test163 {

    public static void main(String[] args){

        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> 100);

        CompletableFuture<String> result = future.handle((value,exception) -> {

            if(exception != null){

                return "Something Went wrong";

            }

            return "Result: " + value;

        });

        System.out.println(result.join());




        CompletableFuture<Integer> future1 =
                CompletableFuture.supplyAsync(() -> {

                    throw new RuntimeException("Database Error");

                });

        CompletableFuture<String> result1 =
                future1.handle((value, exception) -> {

                    if (exception != null) {
                        return "Error: " + exception.getMessage();
                    }

                    return "Result: " + value;
                });

        System.out.println(result1.join());

    }

}
