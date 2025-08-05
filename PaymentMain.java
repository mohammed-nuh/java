interface PaymentProcessor {

    void processPayment(double amount);

    default void paymentDetails() {
        System.out.println("Processing payment...");
    }
}

class CreditCardPayment implements PaymentProcessor {

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing credit card payment of $" + amount);

    }
}

class PayPalPayment implements PaymentProcessor {

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing PayPal payment of $" + amount);
    }
}

public class PaymentMain {
    public static void main(String[] args) {

        PaymentProcessor creditCardPayment = new CreditCardPayment();
        creditCardPayment.processPayment(150.0);
        creditCardPayment.paymentDetails();

        PaymentProcessor payPalPayment = new PayPalPayment();
        payPalPayment.processPayment(75.0);
        payPalPayment.paymentDetails();

        PaymentProcessor paymentProcessor = new PaymentProcessor();
    }
}