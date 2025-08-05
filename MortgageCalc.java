import java.util.Scanner;

public class MortgageCalc {
    public static void main(String[] args) {
        // Input
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter principal amount: ");
        double P = scanner.nextDouble();

        System.out.print("Enter annual interest rate: ");
        double R = scanner.nextDouble();

        System.out.print("Enter loan period in years: ");
        double LP = scanner.nextDouble();
        scanner.close();

        // Declaring and intialising some variables
        double M; // monthly payments
        double r = R / 100 / 12; // monthly interest rate
        double n = LP * 12; // no of payments

        // Calculation
        M = (P * r * Math.pow(1 + r, n)) / (Math.pow(1 + r, n) - 1);

        // Output
        System.out.println("Monthly mortgage payment: $" + Math.round(M));
    }
}
