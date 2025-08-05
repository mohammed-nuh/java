import java.util.Scanner;

public class ExceptionHandlingDemo {

    public static void main(String[] args) {
        int numerator = 10;
        int denominator = 0;
        Scanner scanner;
        try {
            scanner = new Scanner(System.in);
            int result = divide(numerator, denominator);
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        } finally {
            // This block always executes, regardless of whether an exception was thrown
            System.out.println("<=== In Finally Block ===> Division operation attempted.");
            scanner.close();
        }
        System.out.println("After Try Catch");
    }

    // Method to perform division
    public static int divide(int a, int b) {
        return a / b;
    }
}