import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

public class Test176 {

    public static void main(String[] args){

        Executor executor = CompletableFuture.delayedExecutor(3, TimeUnit.SECONDS);

        System.out.println("Task is Completed");

        CompletableFuture.runAsync(() -> {

            System.out.println("Task Executed");

        },executor).join();

        System.out.println("Main Method Finished");

    }

}
