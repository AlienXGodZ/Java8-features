import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class Test175 {

    public static void main(String[] args){

        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() ->{

            try{
                Thread.sleep(5000);
            }catch (InterruptedException e){
                System.out.println("Error");
            }

           return 100;

        });

        future.orTimeout(2, TimeUnit.SECONDS);

        try{
            System.out.println(future.join());
        } catch (CompletionException e) {
            System.out.println("Time Limit Exceeded");
        }




        CompletableFuture<String> future1 =
                CompletableFuture.supplyAsync(() -> {
                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }

                    return "Java";
                });

        future1.completeOnTimeout(
                "Default Value",
                2,
                TimeUnit.SECONDS
        );

        System.out.println(future1.join());


        CompletableFuture<String> future2 =
                new CompletableFuture<>();

        future2.completeOnTimeout(
                "Guest",
                1,
                TimeUnit.SECONDS
        );

        System.out.println(future2.join());

    }

}
