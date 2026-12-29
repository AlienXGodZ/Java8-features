import java.util.concurrent.CompletableFuture;

public class Test166 {

    public static void main(String[] args){

        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(()-> {

            System.out.println("Task1 Completed");

            return 100;
        });

        CompletableFuture<Integer> future1 = CompletableFuture.supplyAsync(() -> {

            System.out.println("Task2 Completed");

            return 200;

        });

        CompletableFuture<Void> all = CompletableFuture.allOf(future,future1);

        all.join();

        System.out.println("All Task Completed");





        CompletableFuture<Integer> f1 =
                CompletableFuture.supplyAsync(() -> 100);

        CompletableFuture<Integer> f2 =
                CompletableFuture.supplyAsync(() -> 200);

        CompletableFuture<Integer> f3 =
                CompletableFuture.supplyAsync(() -> 300);

        CompletableFuture<Void> all1 =
                CompletableFuture.allOf(f1, f2, f3);

        all1.join();

        int a = f1.join();
        int b = f2.join();
        int c = f3.join();

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);

        System.out.println("Total: " + (a + b + c));




        CompletableFuture<Integer> f12 =
                CompletableFuture.supplyAsync(() -> 10);

        CompletableFuture<Integer> f22 =
                CompletableFuture.supplyAsync(() -> 20);

        CompletableFuture<Void> all2 =
                CompletableFuture.allOf(f12, f22);

        all2.join();

        System.out.println(f12.join() + f22.join());




    }
}
