import java.util.Scanner;

public class DoWhileLoop2 {

    public static void main(String[] args) {

        // 1. condition is checked at the end
        // 2. loop will execute at least once
        // 3. Semicolon must at the end
        int n;
        System.out.println("**** Factorial Calculation Program ****");
        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println("Enter a number. Enter 0 to quit the program");
            n = scanner.nextInt();

            if (n != 0) {
                int fact = getFactorial(n);
                System.out.println("Factorail of " + n + " = " + fact);
            }
        } while (n != 0); // terminate when n == 0

        scanner.close();
    }

    public static int getFactorial(int n) {
        int fact = 1;
        int i = 2;
        while (i <= n) {
            fact = fact * i; // 2 * 1 = fact
            i++;
        }
        return fact;
    }
}