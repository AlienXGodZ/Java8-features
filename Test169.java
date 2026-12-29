import java.util.concurrent.CompletableFuture;

public class Test169 {

    public static void main(String[] args){

        CompletableFuture<Integer> future = new CompletableFuture<>();

        boolean result = future.complete(100);

        System.out.println(result);

        System.out.println(future.join());



        CompletableFuture<Integer> future1 = new CompletableFuture<>();

        boolean result1 = future1.complete(100);

        boolean result2 = future1.complete(200);

        System.out.println(result1);

        System.out.println(result2);

        System.out.println(future1.join());




        CompletableFuture<Integer> future12 = new CompletableFuture<>();

        CompletableFuture<Integer> future21 = new CompletableFuture<>();

        boolean result11 = future12.complete(100);

        boolean result12 = future21.complete(200);

        System.out.println(result11);
        System.out.println(result12);

        System.out.println(future12.join());

        System.out.println(future21.join());

    }

}
