class BankAccount {
    double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    public void displayBalance() {
        System.out.println("Balance = " + this.balance);
    }

    public void depositBalance(double amount) {
        this.balance += amount;
    }
}

class SavingsAccount extends BankAccount {
    SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    public void displayBalance() {
        System.out.println("Savings Account Bal = " + this.balance);
    }
}

public class FinalWithMethod {
    public static void main(String[] args) {
        SavingsAccount a1 = new SavingsAccount(8000);
        a1.displayBalance();
    }
}
