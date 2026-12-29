import java.util.concurrent.CompletableFuture;

public class Test153 {

    public static void main(String[] args){

        CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {

            System.out.println("Task 1 Runnning");

        });

        future.thenRun(() ->{

            System.out.println("Task 2 Running");

        });

        future.join();

    }

}
