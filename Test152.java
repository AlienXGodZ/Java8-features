import java.util.concurrent.CompletableFuture;

public class Test152 {

    public static void main(String[] args){

        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> {

            return 10000;

        });

        CompletableFuture<Void> result = future.thenAccept((number) -> {

            System.out.println("Employee Salary: " + number);

        });

        result.join();








    }

}
