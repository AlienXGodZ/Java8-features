import java.util.Comparator;
import java.util.concurrent.CompletableFuture;

public class Test154 {

    public static void main(String[] args){

        CompletableFuture<Void> payment = CompletableFuture.runAsync(() ->{

            System.out.println("Payment successfully");

        });

        CompletableFuture<Void> Notification = payment.thenRun(() ->{

            System.out.println("Sending Notification");

        });

        Notification.join();

    }
}
