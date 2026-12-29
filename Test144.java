import java.util.concurrent.CompletableFuture;

public class Test144{

    public static void main(String[] args){

        System.out.println("Main started");

        CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {

            System.out.println("Task Running");

            try {
                Thread.sleep(3000);
            }catch (InterruptedException e){
                e.printStackTrace();
            }

            System.out.println("Task Completed");

        });

        System.out.println("Main continues Working");

        future.join();

        System.out.println("Main Finished");

    }

}