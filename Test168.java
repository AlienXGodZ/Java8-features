import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class Test168 {

    public static void main(String[] args)throws InterruptedException, ExecutionException {

        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> {

            System.out.println("HI");
            return 100;

        });

        Integer result = future.get();

        System.out.println(result);


        CompletableFuture<Integer> future1 = CompletableFuture.supplyAsync(() -> {

            try{
                Thread.sleep(3000);
            }catch (InterruptedException e){
                System.out.println("Error");
            }

            return 100;


        });

        System.out.println(future1.getNow(0));

        System.out.println(future1.join());

    }

}
