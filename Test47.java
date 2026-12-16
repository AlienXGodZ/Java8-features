interface Payment {

    void pay();

    default void receipt() {
        System.out.println("Payment receipt generated");
    }

    static void bankInfo() {
        System.out.println("Bank payment system");
    }
}

class UpiPayment implements Payment {

    @Override
    public void pay() {
        System.out.println("UPI payment successful");
    }
}

public class Test47 {

    public static void main(String[] args) {

        UpiPayment upi = new UpiPayment();

        upi.pay();

        upi.receipt();

        Payment.bankInfo();
    }
}