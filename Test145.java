import java.util.concurrent.CompletableFuture;

public class Test145 {

    public static void main(String[] args){

        CompletableFuture<Void> future = CompletableFuture.runAsync(() ->{

            System.out.println("Task is Running");

        });

        System.out.println("Allen");

        System.out.println("Joan");

        future.join();

        System.out.println("Main Completed");

    }

}
