public class EncapPractice {
    public static void main(String[] args) {
        BankAccount ac1 = new BankAccount("ABCD1234", 85000.75);
        System.out.println("AccNo: " + ac1.getAccNo());
        System.out.println("Balance " + ac1.getBalance());
        ac1.deposit(5000.0);
        System.out.println("Balance after deposit: " + ac1.getBalance());
        ac1.withdraw(100000.0);
        System.out.println("Balance after withdrawal: " + ac1.getBalance());

    }
}

class BankAccount {
    private String accountNumber;
    private double balance;

    BankAccount(String a, double b) {
        this.accountNumber = a;
        this.balance = b;
    }

    String getAccNo() {
        return this.accountNumber;
    }

    double getBalance() {
        return this.balance;
    }

    void deposit(double amount) {
        this.balance += amount;
    }

    void withdraw(double amount) {
        if (this.balance > amount) {
            this.balance -= amount;
        } else {
            System.out.println("You dont have the amount to withdraw.");
        }
    }
}
