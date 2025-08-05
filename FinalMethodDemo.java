class PaymentProcessor {

    public final void validateTransaction(String transactionId) {
        // Secure validation logic
        System.out.println("Validating transaction with ID: " + transactionId);
    }

    public void processPayment(double amount) {
        System.out.println("Processing payment of $" + amount);
    }
}

class CreditCardPayment extends PaymentProcessor {

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing credit card payment of $" + amount);
    }

    // The following method will cause a compile-time error because
    // validateTransaction is final in the superclass
    // @Override
    // public void validateTransaction(String transactionId
        // System.out.println("Validating transaction in a different way.");
    // }
}

public class FinalMethodDemo {
    public static void main(String[] args) {
        PaymentProcessor payment = new CreditCardPayment();
        // A reference of parent class can hold an object of child class
        // Because of Inheritance (IS - A Relationship)
        // CreditCardPayment is a PaymentProcessor

        payment.validateTransaction("TXN12345");
        payment.processPayment(150.0);
    }
}